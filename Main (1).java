import java.util.*;
public class Main {
    public static void main(String[] args) {
      double nota1 = 7;
      double nota2 = 8;
      double nota3 = 9;
      double nota4 =10;
     
      double bimestre1 = (nota1+nota2)/2;
      double bimestre2 = (nota3+nota4)/2;
      
      System.out.println("a nota do primeiro bimestre é:"+bimestre1);
      System.out.println("a nota do segundo bimestre é:"+bimestre2);
      
      double semestre1 = (nota1+nota2+nota3+nota4)/4;
      System.out.println("a nota do primeiro semestre é:"+semestre1);
      
      double nota5 = 6;
      double nota6 = 4;
      double nota7 = 8;
      double nota8 = 9;
      
      double bimestre3 = (nota5+nota6)/2;
      double bimestre4 = (nota7+nota8)/2;
      
      
      System.out.println("a nota do terceiro bimestre é:"+bimestre3);
      System.out.println("a nota do quarto bimestre é:"+bimestre4);
      
      double semestre2 = (nota5+nota6+nota7+nota8)/4;
      System.out.println("a nota do segundo semestre é:"+semestre2);
  
      double notafinal = (semestre1+semestre2)/2;
      System.out.println("a nota da notafinal é:"+notafinal);
  }
}