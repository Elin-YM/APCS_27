/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		Wizard [] wizards=new Wizard [100];
		Warrior [] warriors= new Warrior[100];
		for (int i = 0; i<wizards.length; i++)
		{
			wizards[i]=new Wizard();
			warriors[i]=new Warrior();
		}
		int WizDead=0;
		int WarDead=0;
		
		while (!wizards[wizards.length-1].isDead() && !warriors[warriors.length-1].isDead())
		{
			wizards[WizDead].attack(warriors[WarDead]);
			if (warriors[WarDead].isDead())
			{
				
				if (warriors[warriors.length-1].isDead())
				{
					
					System.out.println("The wizards win with " + (wizards.length-WizDead) + " left");
					break;
				}
				WarDead++;
			}
			warriors[WarDead].attack(wizards[WizDead]);
			if (wizards[WizDead].isDead())
			{
				
				if (wizards[wizards.length-1].isDead())
				{
					
					System.out.println("The warriors win with " + (warriors.length-WarDead) + " left");
					break;
				}
				WizDead++;
			}
			
		}

	}
}
