package repository;

import entity.Team;

public class TeamRepository {
	
	public static Team getMITeamDetails() {
		Team team= new Team();
		team.setId(101);
		team.setTeamName("Mumbai Indian");
		team.setCaptainName("Hardik Pandya");
		team.setCoachName("Jaywardhan");
		team.setnRR((float) 2.23);
		team.setShortname("MI");
		team.setQualified(false);
		return team;
	}
		
	public static Team getKKRTeamDetails() {
		Team team= new Team();
		
		team.setId(102);
		team.setTeamName("KKR");
		team.setCaptainName("Ajnikya Rahane");
		team.setCoachName("Chandrakant Pandit");
		team.setnRR((float) 3.23);
		team.setShortname("KKR");
		team.setQualified(false);
		return team;
		
		
	}
	public static Team getRCBTeamDetails() {
		Team team= new Team();
		
		team.setId(103);
		team.setTeamName("RCB");
		team.setCaptainName("Rajat Patidar");
		team.setCoachName("Andy Flower");
		team.setnRR((float) 4.56);
		team.setShortname("RCB");
		team.setQualified(true);
		return team;
		
		
	}
	public static Team getCSKTeamDetails() {
		Team team= new Team();
		
		team.setId(104);
		team.setTeamName("CSK");
		team.setCaptainName("MS Dhoni");
		team.setCoachName("Stephen Fleming");
		team.setnRR((float) 7.23);
		team.setShortname("CSK");
		team.setQualified(true);
		return team;
		
		
	}
	public static Team getDCTeamDetails() {
		Team team= new Team();
		
		team.setId(105);
		team.setTeamName("DC");
		team.setCaptainName("Axar Patel");
		team.setCoachName("Hemang Badani");
		team.setnRR((float) 5.55);
		team.setShortname("DC");
		team.setQualified(false);
		return team;
		
		
	}
	public static Team getLSGTeamDetails() {
		Team team= new Team();
		
		team.setId(106);
		team.setTeamName("LSG");
		team.setCaptainName("Rishabh Pant");
		team.setCoachName("Justin Langer");
		team.setnRR((float) 6.23);
		team.setShortname("LSG");
		team.setQualified(false);
		return team;
		
		
	}
	public static Team getPKTeamDetails() {
		Team team= new Team();
		
		team.setId(107);
		team.setTeamName("PK");
		team.setCaptainName("Shreyas Iyer");
		team.setCoachName("Ricky Ponting");
		team.setnRR((float) 8.66);
		team.setShortname("PK");
		team.setQualified(true);
		return team;
		
		
	}
	public static Team getSRHTeamDetails() {
		Team team= new Team();
		
		team.setId(108);
		team.setTeamName("SRH");
		team.setCaptainName("Pat Cummins");
		team.setCoachName("Daniel Vettori");
		team.setnRR((float) 4.43);
		team.setShortname("SRH");
		team.setQualified(false);
		return team;
		
		
	}
	public static Team getRRTeamDetails() {
		Team team= new Team();
		
		team.setId(109);
		team.setTeamName("RR");
		team.setCaptainName("Sanju Samson");
		team.setCoachName("Rahul Dravid");
		team.setnRR((float) 5.63);
		team.setShortname("RR");
		team.setQualified(false);
		return team;
		
		
	}
	public static Team getGTTeamDetails() {
		Team team= new Team();
		
		team.setId(110);
		team.setTeamName("GT");
		team.setCaptainName("Shubman Gill");
		team.setCoachName("Ashish Nehra");
		team.setnRR((float) 2.23);
		team.setShortname("GT");
		team.setQualified(false);
		return team;
		
		
	}

	
	
	}




