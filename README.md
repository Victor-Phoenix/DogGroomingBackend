# Dog Grooming App TODO

## Now
- [X] Shift entity (groomer, day, start time, end time), seeded for Kristina
  - [X] Decide the shape first: one row per working day, or seven fields on Groomer
  - [X] Determine how lunch localTime will work with timeStart and endTime
   -- Determined that we need two entities, WeeklyAvailability, and DailyShiftLog. WeeklyAvailability (WA) will be used as a recurring default for the groomer. DailyShiftLog (DL) will be used to log actual times the employee clocks in and out for their shift and lunch. WA has variables called defaultLunchStart and lunchDurationMinutes, which DL uses as the baseline to check that the employee's actual shift and lunch times stay in compliance.
 
- [ ] Move visit LocalDateTime from Appointment to Booking
- [ ] Replace LocalDateTime on Appointment with service duration
- [ ] Refactor createAppointment into createBooking with validation rules:
  - [ ] Allow bookings only at or after shift start, outside lunch, and ending before shift end
  - [ ] Check existing active Booking records for the groomer on that date to prevent overlapping visits

## Next
- [ ] Support creating a Booking containing one or more per-pet Appointment items end-to-end


## Scaling Concerns for the Future
Booking table growth & query cost: Booking will grow faster than reference tables like Groomer or WeeklyAvailability, and high read/write volume on date-range and groomer availability lookups can increase query cost over time.

  - **Planned mitigations:** Add a composite index on (groomer_id, start_date_time), avoid N+1 queries on related entities, and monitor slow queries with EXPLAIN ANALYZE before over-engineering.

  - **Future split:** If scheduling and notifications become heavy bottlenecks, extract those modules from the monolith later.
