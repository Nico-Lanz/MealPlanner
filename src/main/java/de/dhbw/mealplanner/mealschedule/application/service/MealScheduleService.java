package de.dhbw.mealplanner.mealschedule.application.service;

import de.dhbw.mealplanner.mealschedule.application.port.in.AddMealSlotCommand;
import de.dhbw.mealplanner.mealschedule.application.port.in.IMealScheduleUseCases;
import de.dhbw.mealplanner.mealschedule.application.port.in.RemoveMealSlotCommand;
import de.dhbw.mealplanner.mealschedule.application.port.in.UpdateMealSlotCommand;
import de.dhbw.mealplanner.mealschedule.application.port.out.IMealScheduleRepositoryPort;
import de.dhbw.mealplanner.mealschedule.domain.model.MealSchedule;
import de.dhbw.mealplanner.mealschedule.domain.model.MealSlot;
import de.dhbw.mealplanner.mealschedule.domain.vo.MealSlotName;
import de.dhbw.mealplanner.mealschedule.domain.vo.TimeWindow;
import org.springframework.stereotype.Service;

import java.time.LocalTime;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Service
public class MealScheduleService implements IMealScheduleUseCases {

    private final IMealScheduleRepositoryPort mealScheduleRepository;

    public MealScheduleService(IMealScheduleRepositoryPort mealScheduleRepository) {
        this.mealScheduleRepository = Objects.requireNonNull(mealScheduleRepository);
    }

    @Override
    public MealSchedule getCurrentMealSchedule() {
        return findCurrentMealSchedule();
    }

    @Override
    public MealSchedule createDefaultMealSchedule() {
        if (mealScheduleRepository.findCurrent().isPresent()) {
            throw new MealScheduleAlreadyExistsException();
        }
        return mealScheduleRepository.save(MealSchedule.createDefault());
    }

    @Override
    public MealSchedule addMealSlot(AddMealSlotCommand command) {
        Objects.requireNonNull(command);

        MealSchedule schedule = findCurrentMealSchedule();
        MealSlot slot = MealSlot.createNew(
                new MealSlotName(command.name()),
                new TimeWindow(command.start(), command.end()),
                command.orderIndex()
        );
        return mealScheduleRepository.save(schedule.addSlot(slot));
    }

    @Override
    public MealSchedule updateMealSlot(UpdateMealSlotCommand command) {
        Objects.requireNonNull(command);

        MealSchedule schedule = findCurrentMealSchedule();
        MealSlot existingSlot = findSlot(schedule, command.mealSlotId());
        MealSlot updatedSlot = existingSlot
                .rename(new MealSlotName(command.name()))
                .changeTimeWindow(new TimeWindow(command.start(), command.end()))
                .withOrderIndex(command.orderIndex());

        return mealScheduleRepository.save(schedule.updateSlot(updatedSlot));
    }

    @Override
    public MealSchedule removeMealSlot(RemoveMealSlotCommand command) {
        Objects.requireNonNull(command);

        MealSchedule schedule = findCurrentMealSchedule();
        findSlot(schedule, command.mealSlotId());
        return mealScheduleRepository.save(schedule.removeSlot(command.mealSlotId()));
    }

    @Override
    public Optional<MealSlot> findMealSlotForTime(LocalTime time) {
        return findCurrentMealSchedule().findSlotForTime(time);
    }

    private MealSchedule findCurrentMealSchedule() {
        return mealScheduleRepository.findCurrent()
                .orElseThrow(MealScheduleNotFoundException::new);
    }

    private MealSlot findSlot(MealSchedule schedule, UUID slotId) {
        return schedule.slots().stream()
                .filter(slot -> slot.id().equals(slotId))
                .findFirst()
                .orElseThrow(() -> new MealSlotNotFoundException(slotId));
    }
}
