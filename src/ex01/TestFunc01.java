package ex01;

import java.util.Scanner;

/* 
 * 번호 이름 국어 영어 수학
 * num, name, kor, eng, mat
 * 1  	유진 100   90   80 
 * 2  카리나  25   30   70 
 * 3  	원영  45   90  100 
 * 4  	유진 100   20   60 
 * 
 * 계산
 * tot   = kor + eng + mat
 * avg 	 = tot / 3.0
 * grade =
 * 
 * 출력
 * 번호 이름  총점 평균 등급
 * num, name, tot, avg, grade
 * 
 * ddd
 */
public class TestFunc01 {
	// 지역변수 : local vairable {}안에서 만들었고 {} 벗어나면 사라짐
	// 전역변수 : global class에 전역변수생성 위치(모든 함수의 위)에서 만든 변수
	// 			  class 끝날 때 까지 존재
	//			  함수가 전역변수를 공유하기 위해
	
	
	// 전역변수 영역
	static int 		num;
	static String  name;
	static int		kor;
	static int		eng;
	static int		mat;
	
	static int		tot;
	static double	avg;
	static char   grade;
	
	
	
	public static void main(String[] args) {
		// IPO : Input, Process, Output
		input();
		process();
		output();
		
	}
// input()
	private static void input() {
		System.out.println("input");
		Scanner 	in	 = new Scanner(System.in);
		System.out.println("입력 : 번호, 이름, 국어, 영어, 수학");
		String		line = in.nextLine().trim(); 	// "1 유진 100   90   80 "
		String	[]	li	 = line.trim().split(",");
		num				 = Integer.parseInt(li[0].trim() );	//"1"
		name			 = li[1].trim();					//"유진"
		kor				 = Integer.parseInt(li[2].trim() ); // "100"
		eng				 = Integer.parseInt(li[3].trim() ); // " 90"
		mat				 = Integer.parseInt(li[4].trim() ); // " 80"
		
	}
// process()
	private static void process() {
		System.out.println("process");
		// 			  0   1   2   3   4   5   6   7   8   9  
		char [] g = {'F','F','F','F','F','A','D','C','B','A'};
		
		tot   = kor + eng + mat;
		avg   = tot / 3.0;
		grade = g [ (int) avg / 10 ];
		
	}
// output()
	private static void output() {
		System.out.println("output");
		System.out.println( "번호 이름  총점 평균 등급");
		System.out.printf( "%3d  %s   %3d  %.2f   %c \n",
									num, name, tot, avg, grade);
	}
}
