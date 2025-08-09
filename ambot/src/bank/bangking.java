/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bank;

/**
 *
 * @author Nino
 */
public class bangking {
    int accnum = 1234;
    int pin = 1234;
    public boolean virify(int acc, int pn){
        if(acc == accnum && pn == pin){
            return true;
        }else{
            return false;
        }
    }
}
