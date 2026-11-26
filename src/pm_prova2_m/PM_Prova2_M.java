/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pm_prova2_m;

import java.util.ArrayList;
import java.util.Scanner;
import static pm_prova2_m.StatusVeiculo.DISPONIVEL;
import static pm_prova2_m.StatusVeiculo.MANUTENCAO;

/**
 *
 * @author glbra
 */
public class PM_Prova2_M {

    /**
     * @param args the command line arguments
     */
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcao;
        
        
        
         ArrayList<Veiculo> Vec = new ArrayList<>();
         ArrayList<Veiculo> Al = new ArrayList<>();
         Veiculo V = new Moto();
         //V("AA", "AA", "2020", "12.20", "12.90", DISPONIVEL, "12"); 
         //V("AA", "AA", "2020", "12.20", "12.90", DISPONIVEL, "12"); 
         //V("AA", "AA", "2020", "12.20", "12.90", DISPONIVEL, "12"); 
         
        
      do {

            System.out.println("\n===== MECANICA =====");
            System.out.println("1- Associar veículos a um aluguel");
            
            System.out.println("2- Exibir todos os veículos cadastrados");
            System.out.println("3-Exibir todos os alugueis cadastrados ");
            System.out.println("4-Exibir apenas veículos disponíveis ");
            System.out.println("5-Avaliar objetos que implementam a interface Avaliavel");
            System.out.println("6-  Realizar inspeção em veículos que implementam a interface Inspecionavel");
            System.out.println("7-  Remover veículos em manutenção do sistema");
           
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = sc.nextInt();

            if(opcao == 1){
                
            }else if(opcao == 2){
                 for(int i = 0; i< Vec.size(); i++){
                        System.out.println("Veiculo: " + i);
                   }
            }
            else if(opcao ==3){
               
                   for(int i = 0; i< Vec.size(); i++){
                        System.out.println("Alugel: " + i);
                   }
                   
            }else if(opcao == 4){
              if(V.equals(DISPONIVEL)){
                    for(int i = 0; i< Vec.size(); i++){
                        System.out.println("Veiculo: " + i);
                   }
            }else if(opcao == 5){
                V.avaliar(12);
            }else if(opcao == 6){
               
            }else if(opcao == 7){
                  if(V.equals(MANUTENCAO)){
                   for(int i = 0; i< Vec.size(); i++){
                        Vec.remove(i);
                   }
                   
                }
            }
            

        } while (opcao != 0);
        
        
      }
      
      

