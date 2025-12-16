package com.ss.event.service;

import com.ss.event.dto.EventRegistrationDTO;
import com.ss.event.enums.EventStatus;
import com.ss.event.model.DiscountCode;
import com.ss.event.model.EventDetails;
import com.ss.event.model.EventRegistration;
import com.ss.event.model.MyUserDetails;
import com.ss.event.repository.DiscountRepository;
import com.ss.event.repository.EventRegistrationRepository;
import com.ss.event.repository.EventRepository;
import com.ss.event.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public  class EventRegistrationServiceImpl implements EventRegistrationService {

    private final EventRegistrationRepository registrationRepository;
    private final UserRepository userRepository;
    private final EventRepository eventRepository;
    private final DiscountRepository discountRepository;
    private final ModelMapper modelMapper;

    /**
     * Registers a user for a given event, applying discount code if applicable.
     */

    @Override
    public String registerForEvent(EventRegistrationDTO dto) {
        EventDetails event = eventRepository.findById(dto.getEvent())
                .orElseThrow(() -> new RuntimeException("Event not found"));

        // Check event capacity
        if (event.getCurrentParticipants() + dto.getNoOfPeople() > event.getMaxParticipants()) {
            throw new RuntimeException("Event is full or exceeds allowed participants");
        }

        // Fetch user
        MyUserDetails user = userRepository.findById(dto.getRegistrant())
                .orElseThrow(() -> new RuntimeException("MyUserDetails not found"));

        // Fetch discount (if any)
        DiscountCode discount = null;
        if (dto.getDiscountCodeValue() != null) {
            discount = discountRepository.findByDiscountCode(dto.getDiscountCodeValue())
                    .orElseThrow(() -> new RuntimeException("Invalid discount code"));

            if (!discount.getIsActive() || discount.getCurrentUsers() >= discount.getMaxUsers()) {
                throw new RuntimeException("Discount code is inactive or exhausted");
            }
            if (LocalDateTime.now().isBefore(discount.getValidFrom()) ||
                    LocalDateTime.now().isAfter(discount.getValidUntil())) {
                throw new RuntimeException("Discount code not valid right now");
            }

            // Increment discount usage
            discount.setCurrentUsers(discount.getCurrentUsers() + 1);
            discountRepository.save(discount);
        }

        // ✅ Decide base price per person
        double costPerPerson = LocalDateTime.now().isBefore(event.getEarlyBirdEndDate())
                ? event.getEarlyBirdCost()
                : event.getBaseCost();

        // ✅ Apply discount if provided
        if (discount != null) {
            System.out.println("DEBUG: Discount Amount: " + discount.getDiscount());
            // ✅ Option 1: If discount is a flat amount per person
            costPerPerson -= discount.getDiscount();

            // ✅ Prevent negative cost
            if (costPerPerson < 0) {
                costPerPerson = 0;
            }
            System.out.println("DEBUG: Cost per person after discount: " + costPerPerson);
        }

        // ✅ Total fee
        double finalFee = costPerPerson * dto.getNoOfPeople();

        // ✅ Build and save registration
        EventRegistration registration = EventRegistration.builder()
                .event(event)
                .registrant(user)
                .idProof(dto.getIdProof())
                .discountCode(discount)
                .finalFee(finalFee)
                .registrationDate(LocalDateTime.now())
                .status(EventStatus.REGISTERED)
                .noOfPeople(dto.getNoOfPeople())
                .build();

        registrationRepository.save(registration);

        // ✅ Update participant count
        event.setCurrentParticipants(event.getCurrentParticipants() + dto.getNoOfPeople());
        eventRepository.save(event);

        return "Registration successful. Final fee: " + finalFee;
    }


    //* Registers a user (alternative method for admin/internal use)
    // */
        public String registerUser (EventRegistrationDTO dto){
            // Fetch user and event
            MyUserDetails user = userRepository.findById(dto.getRegistrant())
                    .orElseThrow(()-> new RuntimeException("MyUserDetails not found"));

            EventDetails event = eventRepository.findById(dto.getEvent())
                    .orElseThrow(() -> new RuntimeException("Event not found"));

            // ✅ Check event status - only allow registrations for UPCOMING or ONGOING events
            if (event.getStatus() == EventStatus.COMPLETED) {
                throw new RuntimeException("Event registration closed - event is already completed");
            }
            if (event.getStatus() == EventStatus.CANCELLED) {
                throw new RuntimeException("Event registration closed - event has been cancelled");
            }
            if (event.getStatus() != EventStatus.UPCOMING && event.getStatus() != EventStatus.ONGOING) {
                throw new RuntimeException("Event registration not available for current event status: " + event.getStatus());
            }

            // Validate participant count
            if (event.getCurrentParticipants() + dto.getNoOfPeople() > event.getMaxParticipants())
                throw new RuntimeException("Max participants reached");

            //  Discount logic
            DiscountCode discount = null;
            double discountAmount = 0;
            if (dto.getDiscountCodeValue() != null) {
                String  discountCodeStr = dto.getDiscountCodeValue();
                discount = discountRepository.findByDiscountCode(discountCodeStr)
                        .orElseThrow(() -> new RuntimeException("Invalid discount code"));

                if (!discount.getIsActive())
                    throw new RuntimeException("Discount not active");

                // Use the calculated discount amount from the discount code
                discountAmount = discount.getDiscount();
            }

            // Calculate final fee with early bird discount consideration
            double cost = (LocalDateTime.now().isBefore(event.getEarlyBirdEndDate()))
                    ? event.getEarlyBirdCost()
                    : event.getBaseCost();
            double finalfee = (cost - discountAmount) * dto.getNoOfPeople();

            // Save the registration
            EventRegistration registration = EventRegistration.builder()
                    .registrant(user)
                    .event(event)
                    .discountCode(discount)
                    .finalFee(finalfee)
                    .status(EventStatus.COMPLETED)
                    .idProof(dto.getIdProof())
                    .noOfPeople(dto.getNoOfPeople())
                    .registrationDate(LocalDateTime.now())
                    .build();

            registrationRepository.save(registration);

            // Update event with new  participant count
            event.setCurrentParticipants(event.getCurrentParticipants() + dto.getNoOfPeople());
            eventRepository.save(event);

            return "MyUserDetails successfully registered for event. Final fee: " + finalfee;
        }
       /**
       * Fetch all registrations from the database.
       */
        @Override
        public List<EventRegistrationDTO> getAllRegistrations () {
            return registrationRepository.findAll()
                    .stream()
                    .map(reg -> modelMapper.map(reg, EventRegistrationDTO.class))
                    .collect(Collectors.toList());
        }
        /**
        * Fetch all registrations made by a specific user.
        */
        @Override
        public List<EventRegistrationDTO> getRegistrationByUser (String userId){
            return registrationRepository.findByRegistrant_Userid(userId)
                    .stream()
                    .map(reg -> modelMapper.map(reg, EventRegistrationDTO.class))
                    .collect(Collectors.toList());
        }
        /**
         * Fetch all registrations for a specific event.
        */
        @Override
        public List<EventRegistrationDTO> getRegistrationByEvent (String eventId){
            return registrationRepository.findByEvent_EventId(eventId)
                    .stream()
                    .map(reg -> modelMapper.map(reg, EventRegistrationDTO.class))
                    .collect(Collectors.toList());
        }

        @Override
        public EventRegistrationDTO getRegistrationById(String registrationId) {
            EventRegistration registration = registrationRepository.findById(registrationId)
                    .orElseThrow(() -> new RuntimeException("Registration not found"));
            return modelMapper.map(registration, EventRegistrationDTO.class);
        }

        @Override
        public String updateRegistration(String registrationId, EventRegistrationDTO dto) {
            EventRegistration registration = registrationRepository.findById(registrationId)
                    .orElseThrow(() -> new RuntimeException("Registration not found"));
            
            // Update fields
            if (dto.getNoOfPeople() != null) {
                registration.setNoOfPeople(dto.getNoOfPeople());
            }
            if (dto.getIdProof() != null) {
                registration.setIdProof(dto.getIdProof());
            }
            
            registrationRepository.save(registration);
            return "Registration updated successfully";
        }

        @Override
        public String deleteRegistration(String registrationId) {
            registrationRepository.deleteById(registrationId);
            return "Registration deleted successfully";
        }

        @Override
        public String cancelRegistration(String registrationId) {
            EventRegistration registration = registrationRepository.findById(registrationId)
                    .orElseThrow(() -> new RuntimeException("Registration not found"));
            
            registration.setStatus(EventStatus.CANCELLED);
            registrationRepository.save(registration);
            return "Registration cancelled successfully";
        }
    }

