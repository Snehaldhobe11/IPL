package service;

import java.util.Scanner;

import entity.Team;
import repository.TeamRepository;

public class TeamService {
	
	public void selectOption() {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Welcome Cricbuzz Portal");
		System.out.println("Please select following Option");
		System.out.println("1.Get Select Team Details");
		System.out.println("2.Get Details Short Name Team");
		System.out.println("3.Get Details Team ID");
		int input = sc.nextInt();
		System.err.println("You Have Selected Option  is : " + input);
		
		
		switch(input){
			
			
		case 1 :{
			 System.out.println(TeamRepository.getCSKTeamDetails()); 
			 System.out.println(TeamRepository.getDCTeamDetails());
			 System.out.println(TeamRepository.getGTTeamDetails());
			 System.out.println(TeamRepository.getKKRTeamDetails());
			 System.out.println(TeamRepository.getLSGTeamDetails());
			 System.out.println(TeamRepository.getMITeamDetails());
			 System.out.println(TeamRepository.getPKTeamDetails());
			 System.out.println(TeamRepository.getRCBTeamDetails());
			 System.out.println(TeamRepository.getRRTeamDetails());
			 System.out.println(TeamRepository.getSRHTeamDetails());
			 
			 
			 
		 }
		 case 2: {
				System.out.println("Please enter your fav team's short name : ");
				String teamShortName = sc.next();
				System.err.println("entered team short name is  : " + teamShortName);
				getTeamByShortName(teamShortName);
				break;
			}
			case 3 : {
				// for get team details by ID
				// further logic should not have switch case
				System.out.println("Please Enter Team ID: ");	
				int teamId = sc.nextInt();
				System.err.println("Entered Team Id  is : " +  teamId);
			
			if(teamId<=101) {
				System.out.println(TeamRepository.getMITeamDetails());
			}
			if(teamId<=102) {
				System.out.println(TeamRepository.getDCTeamDetails());
			}
			
			if(teamId<=103) {
				System.out.println(TeamRepository.getGTTeamDetails());
			}if(teamId<=104) {
				System.out.println(TeamRepository.getKKRTeamDetails());
			}if(teamId<=105) {
				System.out.println(TeamRepository.getLSGTeamDetails());
			}if(teamId<=106) {
				System.out.println(TeamRepository.getMITeamDetails());
			}if(teamId<=107) {
				System.out.println(TeamRepository.getMITeamDetails());
			}if(teamId<=108) {
				System.out.println(TeamRepository.getMITeamDetails());
			}
			if(teamId<=109) {
				System.out.println(TeamRepository.getMITeamDetails());
			}
			else {
				System.out.println("Invalid Details");
			}
			
			}
			default:
				throw new IllegalArgumentException("Unexpected value: " + input);
			}
		}

		private void getTeamByShortName(String shortName) {
			// here we will write a code logic to get team details by short name
			switch (shortName) {
			case "MI": {
				System.out.println(TeamRepository.getMITeamDetails());
				break;
			}
			case "RCB" : {
				System.out.println(TeamRepository.getRCBTeamDetails());
				break;
			}
			case "GT" : {
				System.out.println(TeamRepository.getGTTeamDetails());
				break;
			}
			case "SRH" : {
				System.out.println(TeamRepository.getSRHTeamDetails());
				break;
			}
			case "RR" : {
				System.out.println(TeamRepository.getRRTeamDetails());
				break;
			}
			case "PK" : {
				System.out.println(TeamRepository.getPKTeamDetails());
				break;
			}
			case "CSK" : {
				System.out.println(TeamRepository.getCSKTeamDetails());
				break;
			}
			case "DC" : {
				System.out.println(TeamRepository.getDCTeamDetails());
				break;
			}
			case "KKR" : {
				System.out.println(TeamRepository.getKKRTeamDetails());
				break;
			}
			case "LSG" : {
				System.out.println(TeamRepository.getRCBTeamDetails());
				break;
			}
			default:
				throw new IllegalArgumentException("Unexpected value: " + shortName);
			}
		}

	
	
		
		
	//}
		

	
	
//	public void printTeamDeatils() {
//		Team team  = TeamRepository.getMITeamRepostory();
//		Team team1  = TeamRepository.getCSKTeamRepostory();
//		System.out.println(team);
		
		
		
//		System.out.println("ID : " + team.getId());
//		System.out.println("TeamName: " + team.getTeamName());
//		System.out.println("CaptainName : " + team.getCaptainName());
//		System.out.println("CoachName: " + team.getCoachName());
//		System.out.println("nRR: " + team.getnRR());
//		System.out.println("IsQualified: " + team.isQualified());
//		
//		System.out.println("======KKR==========");
//		Team team1 = TeamRepository.getKKRTeamRepostory();
//		System.out.println("ID : " +team1.getId());
//		System.out.println("TeamName: " +team1.getTeamName());
//		System.out.println("CaptainName : "+ team1.getCaptainName());
//		System.out.println("CoachName: " + team1.getCoachName());
//		System.out.println("nRR: " + team1.getnRR());
//		System.out.println("IsQualified: " + team1.isQualified());
//		
//		System.out.println("======GT==========");
//		Team team2 = TeamRepository.getGTTeamRepostory();
//		System.out.println("ID : " +team2.getId());
//		System.out.println("TeamName: " +team2.getTeamName());
//		System.out.println("CaptainName : "+ team2.getCaptainName());
//		System.out.println("CoachName: " + team2.getCoachName());
//		System.out.println("nRR: " + team2.getnRR());
//		System.out.println("IsQualified: " + team2.isQualified());
//		
//		
//		System.out.println("======RCB==========");
//		Team team3 = TeamRepository.getRCBTeamRepostory();
//		System.out.println("ID : " +team3.getId());
//		System.out.println("TeamName: " +team3.getTeamName());
//		System.out.println("CaptainName : "+ team3.getCaptainName());
//		System.out.println("CoachName: " + team3.getCoachName());
//		System.out.println("nRR: " + team3.getnRR());
//		System.out.println("IsQualified: " + team3.isQualified());
//		
//		System.out.println("======CSK==========");
//		Team team4 = TeamRepository.getCSKTeamRepostory();
//		System.out.println("ID : " +team4.getId());
//		System.out.println("TeamName: " +team4.getTeamName());
//		System.out.println("CaptainName : "+ team4.getCaptainName());
//		System.out.println("CoachName: " + team4.getCoachName());
//		System.out.println("nRR: " + team4.getnRR());
//		System.out.println("IsQualified: " + team4.isQualified());
//		
//		
//		System.out.println("======DC==========");
//		Team team5 = TeamRepository.getDCTeamRepostory();
//		System.out.println("ID : " +team5.getId());
//		System.out.println("TeamName: " +team5.getTeamName());
//		System.out.println("CaptainName : "+ team5.getCaptainName());
//		System.out.println("CoachName: " + team5.getCoachName());
//		System.out.println("nRR: " + team5.getnRR());
//		System.out.println("IsQualified: " + team5.isQualified());
//		
//		
//		System.out.println("======SRH==========");
//		Team team6 = TeamRepository.getSRHeamRepostory();
//		System.out.println("ID : " +team1.getId());
//		System.out.println("TeamName: " +team6.getTeamName());
//		System.out.println("CaptainName : "+ team6.getCaptainName());
//		System.out.println("CoachName: " + team6.getCoachName());
//		System.out.println("nRR: " + team6.getnRR());
//		System.out.println("IsQualified: " + team6.isQualified());
//		
//		
//		System.out.println("======PK==========");
//		Team team7 = TeamRepository.getPKTeamRepostory();
//		System.out.println("ID : " +team7.getId());
//		System.out.println("TeamName: " +team7.getTeamName());
//		System.out.println("CaptainName : "+ team7.getCaptainName());
//		System.out.println("CoachName: " + team7.getCoachName());
//		System.out.println("nRR: " + team7.getnRR());
//		System.out.println("IsQualified: " + team7.isQualified());
//		
//		
//		System.out.println("======LSG==========");
//		Team team8 = TeamRepository.getLSGTeamRepostory();
//		System.out.println("ID : " +team8.getId());
//		System.out.println("TeamName: " +team8.getTeamName());
//		System.out.println("CaptainName : "+ team8.getCaptainName());
//		System.out.println("CoachName: " + team8.getCoachName());
//		System.out.println("nRR: " + team8.getnRR());
//		System.out.println("IsQualified: " + team8.isQualified());
//		
//		
//		System.out.println("======RCB==========");
//		Team teamRCB = TeamRepository.getRCBTeamRepostory();
//		System.out.println("ID : " +teamRCB.getId());
//		System.out.println("TeamName: " +teamRCB.getTeamName());
//		System.out.println("CaptainName : "+ teamRCB.getCaptainName());
//		System.out.println("CoachName: " + teamRCB.getCoachName());
//		System.out.println("nRR: " + teamRCB.getnRR());
//		System.out.println("IsQualified: " + teamRCB.isQualified());
//		
//		
//		System.out.println("======RR==========");
//		Team teamRR = TeamRepository.getRRTeamRepostory();
//		System.out.println("ID : " +teamRR.getId());
//		System.out.println("TeamName: " +teamRR.getTeamName());
//		System.out.println("CaptainName : "+ teamRR.getCaptainName());
//		System.out.println("CoachName: " + teamRR.getCoachName());
//		System.out.println("nRR: " + teamRR.getnRR());
//		System.out.println("IsQualified: " + teamRR.isQualified());
//				
	}
//}



