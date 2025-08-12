package repository;

import entity.Team;

public class TeamRepository {
	
	public static Team getMITeamRepostory() {
		Team team= new Team();
		team.setId(101);
		team.setTeamName("Mumbai Indian");
		team.setCaptainName("Hardik Pandya");
		team.setCoachName("Jaywardhan");
		team.setnRR((float) 2.23);
		team.setQualified(false);
		return team;
	}
		
	public static Team getKKRTeamRepostory() {
		Team team= new Team();
		
		team.setId(102);
		team.setTeamName("KKR");
		team.setCaptainName("Ajnikya Rahane");
		team.setCoachName("Chandrakant Pandit");
		team.setnRR((float) 3.23);
		team.setQualified(false);
		return team;
		
		
	}
	public static Team getRCBTeamRepostory() {
		Team team= new Team();
		
		team.setId(103);
		team.setTeamName("RCB");
		team.setCaptainName("Rajat Patidar");
		team.setCoachName("Andy Flower");
		team.setnRR((float) 4.56);
		team.setQualified(true);
		return team;
		
		
	}
	public static Team getCSKTeamRepostory() {
		Team team= new Team();
		
		team.setId(104);
		team.setTeamName("CSK");
		team.setCaptainName("MS Dhoni");
		team.setCoachName("Stephen Fleming");
		team.setnRR((float) 7.23);
		team.setQualified(true);
		return team;
		
		
	}
	public static Team getDCTeamRepostory() {
		Team team= new Team();
		
		team.setId(105);
		team.setTeamName("DC");
		team.setCaptainName("Axar Patel");
		team.setCoachName("Hemang Badani");
		team.setnRR((float) 5.55);
		team.setQualified(false);
		return team;
		
		
	}
	public static Team getLSGTeamRepostory() {
		Team team= new Team();
		
		team.setId(106);
		team.setTeamName("LSG");
		team.setCaptainName("Rishabh Pant");
		team.setCoachName("Justin Langer");
		team.setnRR((float) 6.23);
		team.setQualified(false);
		return team;
		
		
	}
	public static Team getPKTeamRepostory() {
		Team team= new Team();
		
		team.setId(107);
		team.setTeamName("PK");
		team.setCaptainName("Shreyas Iyer");
		team.setCoachName("Ricky Ponting");
		team.setnRR((float) 8.66);
		team.setQualified(true);
		return team;
		
		
	}
	public static Team getSRHeamRepostory() {
		Team team= new Team();
		
		team.setId(108);
		team.setTeamName("SRH");
		team.setCaptainName("Pat Cummins");
		team.setCoachName("Daniel Vettori");
		team.setnRR((float) 4.43);
		team.setQualified(false);
		return team;
		
		
	}
	public static Team getRRTeamRepostory() {
		Team team= new Team();
		
		team.setId(109);
		team.setTeamName("RR");
		team.setCaptainName("Sanju Samson");
		team.setCoachName("Rahul Dravid");
		team.setnRR((float) 5.63);
		team.setQualified(false);
		return team;
		
		
	}
	public static Team getGTTeamRepostory() {
		Team team= new Team();
		
		team.setId(110);
		team.setTeamName("GT");
		team.setCaptainName("Shubman Gill");
		team.setCoachName("Ashish Nehra");
		team.setnRR((float) 2.23);
		team.setQualified(false);
		return team;
		
		
	}



}
