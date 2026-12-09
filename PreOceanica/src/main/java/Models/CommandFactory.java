/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Models;

/**
 *
 * @author diego
 */
public class CommandFactory {
    
    
    public static Command getCommand(String[] args){
        String type = args[0].toUpperCase();

        switch (type) {
            case "ATTACK":
                return new CommandAttack(args);
            case "MESSAGE":
                return new CommandMessage(args);
            case "PRIVATE_MESSAGE":
                return new CommandPrivateMessage(args);
            case "GIVEUP":
                return new CommandGiveup(args);
            case "NAME":
                return new CommandName(args);
            case "FIGHTER":
                return new CommandFighter(args);
            case "SELECT":
                return new CommandSelect(args);
            case "READY":
                return new CommandReady(args);
            case "ALL_READY":
                return new CommandAllReady(args);
            case "LOSE":                
                return new CommandLose(args);
            case "GAME_OVER":           
                return new CommandGameOver(args);
            case "HEAL":
                return new CommandHeal(args);
            case "FORCE":
                return new CommandForce(args);
            case "SHIELD":
                return new CommandShield(args);

            default:
                return null;
        }
    }

        
        
    }
    

