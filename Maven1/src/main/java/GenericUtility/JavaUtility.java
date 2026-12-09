package GenericUtility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility {
    public int getRandomNumber() {
        Random random = new Random();
        return random.nextInt(5000);
    }

    public String getSystemDateYYYYMMDD() {
        Date date = new Date();
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        return sdf.format(date);
    }

    public String getRequiredDateYYYYMMDD(int days) {
        Date dateObj = new Date();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Calendar cal = sdf.getCalendar();
        cal.setTime(dateObj);
        cal.add(Calendar.DAY_OF_MONTH, days);
        return sdf.format(cal.getTime());
    }

	public int randomNumber() {
		return 0;
	}
}