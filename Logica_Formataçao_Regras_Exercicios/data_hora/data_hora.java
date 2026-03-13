package data_hora;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class data_hora {

	public static void main(String[] args) {

		LocalDate d01 = LocalDate.now(); // mostrar data atual, data local
		LocalDateTime d02 = LocalDateTime.now(); // mostrar data e hora atual, data local
		Instant d03 = Instant.now(); // data e hora em Londres, data global
		LocalDate d04 = LocalDate.parse("2022-07-10"); // converte texto em objeto tipo data
		LocalDateTime d05 = LocalDateTime.parse("2025-02-09T16:33:38.999267"); // supracitado, mas com horas
		Instant d06 = Instant.parse("2025-02-09T16:33:38.999267z"); // supracitado, mas com horas Londres, mas sem fuso horario
		Instant d07 = Instant.parse("2025-02-09T16:33:38.999267-03:00"); // mostra horario com operação fuso horario


		System.out.println("d01: " +d01);
		System.out.println("d02: " +d02);
		System.out.println("d03: " +d03);
		System.out.println("d04: " +d04);
		System.out.println("d05: " +d05);
		System.out.println("d06: " +d06);
		System.out.println("d07: " +d07);



		DateTimeFormatter fmt01 = DateTimeFormatter.ofPattern("dd/MM/yyyy"); // usado para determinar o padrão inserido
		// LocalDate d08 = LocalDate.parse("10/07/2022"); assim da erro
		LocalDate d08 = LocalDate.parse("15/07/2022", fmt01); // assim funciona pois foi passado com argumento
		// o que representa dia - mes - ano, atraves da classe DateTimeFormatter.
		System.out.println("d08: " +d08);

		DateTimeFormatter fmt02 = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"); // mesma situação do fm01 mas com hora
		LocalDateTime d09 = LocalDateTime.parse("11/03/2023 16:58", fmt02); // exibe no padrão ISO 8601
		// LocalDateTime d09 = LocalDateTime.parse("11/03/2023 16:58", DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
		// pode se fazer assim, passando o DTF como argumento
		System.out.println("d09: " +d09);

		LocalDate d010 = LocalDate.of(2024, 8, 12); // passar yyyy/mm/dd separadamente
		System.out.println("d010: " +d010);

		LocalDateTime d011 = LocalDateTime.of(1954, 10, 11, 15, 57); // passar supracitado mas com horas separadamente
		System.out.println("d010: " +d011);

		// FORMATAR PARA CUSTOMIZADO \\

		DateTimeFormatter fmt03 = DateTimeFormatter.ofPattern("dd/MM/yyyy"); // PRIMEIRO DEFINA FORMATO DESEJADO
		LocalDate d012 = LocalDate.parse("2022-07-10"); // DEFINA UMA HORA USANDO OS OBJETIVOS ACIMA ( ESCOLHI O D012 )
		System.out.println("d012: " +d012.format(fmt03)); // usando o .format e passando o argumento desejado
		// ira imprimir da maneira que esta definido dentro () do fmt03
		System.out.println("d012: " +fmt03.format(d012)); // usando o d012 como argumento tambem funciona, porem
		// tera que iniciar o fmt03 primeiro e passar o d012 como argmento
		System.out.println("d012: " +d012.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))); // iniciando o
		// d012 e passando o proprio metodo da classe como argumento tambem funcoina 


		DateTimeFormatter fmt04 = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
		LocalDateTime d013 = LocalDateTime.parse("2022-07-10T01:30"); // igual exemplos acima, porem com horas, insirar com padraõ ISO para apos
		// customizar de acordo com o DTF
		System.out.println("d013: " +d013.format(fmt04));

		DateTimeFormatter fmt05 = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm").withZone(ZoneId.systemDefault()); // para instant é diferente pois formatar sem
		// fuso horario é impossivel, por isso deve se usar o .withZone para determinar o local antes de imprimir ou usar o .format com o Instant
		// ZoneId.systemDefault() serve para utilizar o fuso horario do sistema do usuario, ele capta essa informação do pc de quem esta usando.
		Instant d014 = Instant.parse("2025-02-09T16:33:38z");

		System.out.println("d014: " + fmt05.format(d014)); // para imprimir um Instant deve se chamar a classe primeiro depois o .format
		// passando o Instant como argumento.

		DateTimeFormatter fmt06 = DateTimeFormatter.ISO_DATE_TIME; // formato predefinido, olhar formatação no site em data_hora txt.
		System.out.println("d013 usando formato predinido: " + d013.format(fmt06));

		DateTimeFormatter fmt07 = DateTimeFormatter.ISO_INSTANT; // por padrão ele usa o fuso horario do pc
		System.out.println("d014 usando formato predefinido: " + fmt07.format(d014)); 

		// CONVERTENDO DATA GLOBAL EM DATA LOCAL \\


		LocalDate r1 = LocalDate.ofInstant(d06, ZoneId.systemDefault()); // metodo para conversão de instant
		System.out.println("Conversão data global para local: " + r1);

		LocalDate r2 = LocalDate.ofInstant(d06, ZoneId.of("Portugal")); // para colocar a data hora do local o metodo se escreve desta forma
		System.out.println("Conversão data global para local: " + r2);

		/*
	 for(String x : ZoneId.getAvailableZoneIds()){
	 System.out.println(x);
	 }
		 */

		// CALCULO DATA HORA \\

		LocalDate lastWeek = d04.minusDays(7); // diminuir ? dias
		LocalDate nextWeek = d04.plusDays(7); // aumentar ? dias

		System.out.println("Semana passada d04: " + lastWeek);
		System.out.println("Semana posterior d04: " + nextWeek);

		LocalDateTime nextWeekTime = d05.plusDays(7); // com LocalDateTime é adicionado mais funções quando chamado o objeto instânciado,  como - ou + M, HRS ou S

		System.out.println("Semana posterior d05 Time: " + nextWeekTime);

		Instant lastWeekInstant = d06.minus(7, ChronoUnit.DAYS ); // para instant não se tem funções diretas para - ou + D, MM, AAAA ou M, HRS e S, tem que se chamar o objeto ChronoUnit como argumento e selecionar se é refernte a D, MM ou AAAA e M, HRS e S.
		Instant nextWeekInstant = d06.plus(7, ChronoUnit.DAYS );

		// DURAÇÃO DE TEMPO \\

		Duration t = Duration.between(nextWeekTime, d05); // calcular tempo entre a semana passada e a semana atual
		// Duration é usado para isso, between é entre e em argumento vem as dats que quermos sab a duração de tempo entre cada.

		System.out.println("t dias = " + t.toDays()); //existem varias propriedades to (como se fosse um toString) quando se chamado um Duration na hora da impressão.

		/*	Duration t1 = Duration.between(lastWeek, d05);

		System.out.println("t1 dias =" + t1.toDays()); 

		este tipo de operação da erro pois não se pode fazer duração de tempo entre dois tipos de localdate
		tem que converter o localdate para localdatetime, ou entre localdatetime com localdate
		 */

		Duration t1 = Duration.between(lastWeek.atTime(0, 0), d05); // para converter usa se a propriedade atTime(?, ?) passando hora e minuto como argumento nesta ordem, ou atStartOfDay - ja atribui como hora o inicio do dia (0, 0)

		System.out.println("t1 dias = " + t1.toDays()); 

	}

}
