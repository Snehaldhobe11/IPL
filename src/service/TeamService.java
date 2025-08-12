package service;

import entity.Team;
import repository.TeamRepository;

public class TeamService {
	
	public void printTeamDeatils() {
		Team team  = TeamRepository.getMITeamRepostory();
		
		System.out.println("ID : " + team.getId());
		System.out.println("TeamName: " + team.getTeamName());
		System.out.println("CaptainName : " + team.getCaptainName());
		System.out.println("CoachName: " + team.getCoachName());
		System.out.println("nRR: " + team.getnRR());
		System.out.println("IsQualified: " + team.isQualified());
		
		System.out.println("======KKR==========");
		Team team1 = TeamRepository.getKKRTeamRepostory();
		System.out.println("ID : " +team1.getId());
		System.out.println("TeamName: " +team1.getTeamName());
		System.out.println("CaptainName : "+ team1.getCaptainName());
		System.out.println("CoachName: " + team1.getCoachName());
		System.out.println("nRR: " + team1.getnRR());
		System.out.println("IsQualified: " + team1.isQualified());
		
		System.out.println("======GT==========");
		Team team2 = TeamRepository.getGTTeamRepostory();
		System.out.println("ID : " +team2.getId());
		System.out.println("TeamName: " +team2.getTeamName());
		System.out.println("CaptainName : "+ team2.getCaptainName());
		System.out.println("CoachName: " + team2.getCoachName());
		System.out.println("nRR: " + team2.getnRR());
		System.out.println("IsQualified: " + team2.isQualified());
		
		
		System.out.println("======RCB==========");
		Team team3 = TeamRepository.getRCBTeamRepostory();
		System.out.println("ID : " +team3.getId());
		System.out.println("TeamName: " +team3.getTeamName());
		System.out.println("CaptainName : "+ team3.getCaptainName());
		System.out.println("CoachName: " + team3.getCoachName());
		System.out.println("nRR: " + team3.getnRR());
		System.out.println("IsQualified: " + team3.isQualified());
		
		System.out.println("======CSK==========");
		Team team4 = TeamRepository.getCSKTeamRepostory();
		System.out.println("ID : " +team4.getId());
		System.out.println("TeamName: " +team4.getTeamName());
		System.out.println("CaptainName : "+ team4.getCaptainName());
		System.out.println("CoachName: " + team4.getCoachName());
		System.out.println("nRR: " + team4.getnRR());
		System.out.println("IsQualified: " + team4.isQualified());
		
		
		System.out.println("======DC==========");
		Team team5 = TeamRepository.getDCTeamRepostory();
		System.out.println("ID : " +team5.getId());
		System.out.println("TeamName: " +team5.getTeamName());
		System.out.println("CaptainName : "+ team5.getCaptainName());
		System.out.println("CoachName: " + team5.getCoachName());
		System.out.println("nRR: " + team5.getnRR());
		System.out.println("IsQualified: " + team5.isQualified());
		
		
		System.out.println("======SRH==========");
		Team team6 = TeamRepository.getSRHeamRepostory();
		System.out.println("ID : " +team1.getId());
		System.out.println("TeamName: " +team6.getTeamName());
		System.out.println("CaptainName : "+ team6.getCaptainName());
		System.out.println("CoachName: " + team6.getCoachName());
		System.out.println("nRR: " + team6.getnRR());
		System.out.println("IsQualified: " + team6.isQualified());
		
		
		System.out.println("======PK==========");
		Team team7 = TeamRepository.getPKTeamRepostory();
		System.out.println("ID : " +team7.getId());
		System.out.println("TeamName: " +team7.getTeamName());
		System.out.println("CaptainName : "+ team7.getCaptainName());
		System.out.println("CoachName: " + team7.getCoachName());
		System.out.println("nRR: " + team7.getnRR());
		System.out.println("IsQualified: " + team7.isQualified());
		
		
		System.out.println("======LSG==========");
		Team team8 = TeamRepository.getLSGTeamRepostory();
		System.out.println("ID : " +team8.getId());
		System.out.println("TeamName: " +team8.getTeamName());
		System.out.println("CaptainName : "+ team8.getCaptainName());
		System.out.println("CoachName: " + team8.getCoachName());
		System.out.println("nRR: " + team8.getnRR());
		System.out.println("IsQualified: " + team8.isQualified());
		
		
		System.out.println("======RCB==========");
		Team teamRCB = TeamRepository.getRCBTeamRepostory();
		System.out.println("ID : " +teamRCB.getId());
		System.out.println("TeamName: " +teamRCB.getTeamName());
		System.out.println("CaptainName : "+ teamRCB.getCaptainName());
		System.out.println("CoachName: " + teamRCB.getCoachName());
		System.out.println("nRR: " + teamRCB.getnRR());
		System.out.println("IsQualified: " + teamRCB.isQualified());
		
		
		System.out.println("======RR==========");
		Team teamRR = TeamRepository.getRRTeamRepostory();
		System.out.println("ID : " +teamRR.getId());
		System.out.println("TeamName: " +teamRR.getTeamName());
		System.out.println("CaptainName : "+ teamRR.getCaptainName());
		System.out.println("CoachName: " + teamRR.getCoachName());
		System.out.println("nRR: " + teamRR.getnRR());
		System.out.println("IsQualified: " + teamRR.isQualified());
				
	}

}
