package ar.edu.unrn.seminario.modelo;

import java.util.Date;
import java.sql.Time;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;

public class FechaUtil {
	 public static Date crearFecha(int año, int mes, int dia, int hora, int minuto) {
	        Calendar cal = Calendar.getInstance();
	        cal.set(Calendar.YEAR, año);
	        cal.set(Calendar.MONTH, mes - 1);
	        cal.set(Calendar.DAY_OF_MONTH, dia);
	        cal.set(Calendar.HOUR_OF_DAY, hora);
	        cal.set(Calendar.MINUTE, minuto);
	        cal.set(Calendar.SECOND, 0);
	        return cal.getTime();
	    }

	    public static Date sumarDias(Date base, int dias) {
	        Calendar cal = Calendar.getInstance();
	        cal.setTime(base);
	        cal.add(Calendar.DAY_OF_MONTH, dias);
	        return cal.getTime();
	    }

	    public static Date sumarHoras(Date base, int horas) {
	        Calendar cal = Calendar.getInstance();
	        cal.setTime(base);
	        cal.add(Calendar.HOUR_OF_DAY, horas);
	        return cal.getTime();
	    }
	    public static String formatear(Date fecha) {
	        return new java.text.SimpleDateFormat("dd/MM/yyyy HH:mm").format(fecha);
	}
	    public static Date sumarMinutos(Date base, int minutos) {
	        Calendar cal = Calendar.getInstance();
	        cal.setTime(base);
	        cal.add(Calendar.MINUTE, minutos);
	        return cal.getTime();
	    }

		public static Date parsearFecha(String fechaTexto) throws ParseException {
    SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
    return formato.parse(fechaTexto);
}

public static Time parsearHora(String horaTexto) throws ParseException {
    SimpleDateFormat formato = new SimpleDateFormat("HH:mm");
    Date hora = formato.parse(horaTexto);
    return new Time(hora.getTime()); // convierte Date a java.sql.Time
}

}
