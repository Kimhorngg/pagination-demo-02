package New_feature;

import java.time.*;
import java.time.format.DateTimeFormatter;

public class Demo {
    public static void main(String[] args) {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd-MM-yyyy   HH:mm:ss");
        LocalDateTime time = LocalDateTime.now();

        System.out.println(time.format(fmt));
        System.out.println(LocalDate.now());
        System.out.println(LocalTime.now());


        ZoneId id = ZoneId.of("Asia/Tokyo");
        ZoneId idKh = ZoneId.of("Asia/Phnom_Penh");
        ZonedDateTime zone = ZonedDateTime.now(id);
//        ZonedDateTime zone = ZonedDateTime.now(id);
        System.out.println("Zone Tokyo: "+zone);
        System.out.println("Zone Phnom Penh: "+ZonedDateTime.now(idKh));

        Instant instant = Instant.now();
        System.out.println("From machine: "+instant);

    }
}
