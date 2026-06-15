package practice;

import java.util.Comparator;

public class Business implements Comparable<Business>{
	
	String id, ownerName, DBAname, street, city, state, zip;
	
	public static final Comparator OWNERNAMECOMPARATOR = new OwnerNameComparator();
	public static final Comparator OWNERNAMEIDCOMPARATOR = new OwnerNameIdComparator();
	
	private static class OwnerNameComparator implements Comparator<Business >{
		@Override
		public int compare(Business a, Business b) {
			// TODO Auto-generated method stub
			return a.getOwnerName().compareTo(b.getOwnerName());
		}
		
	}
	
	private static class OwnerNameIdComparator implements Comparator<Business> {
		@Override
		public int compare(Business b1, Business b2) {
			// TODO Auto-generated method stub
			if(b1.ownerName.equals(b2.ownerName)) {
				return b1.getId().compareTo(b2.getId());
			} 
			else {
				return b1.getOwnerName().compareTo(b2.getOwnerName());
			}
			
		}
		
	}
	
	
	public String getId() {
		return id;
	}




	public void setId(String id) {
		this.id = id;
	}




	public String getOwnerName() {
		return ownerName;
	}




	public void setOwnerName(String ownerName) {
		this.ownerName = ownerName;
	}




	public String getDBAname() {
		return DBAname;
	}




	public void setDBAname(String dBAname) {
		DBAname = dBAname;
	}




	public String getStreet() {
		return street;
	}




	public void setStreet(String street) {
		this.street = street;
	}




	public String getCity() {
		return city;
	}




	public void setCity(String city) {
		this.city = city;
	}




	public String getState() {
		return state;
	}




	public void setState(String state) {
		this.state = state;
	}




	public String getZip() {
		return zip;
	}




	public void setZip(String zip) {
		this.zip = zip;
	}




	public Business(String id, String ownerName, String DBAname, String street, String city, String state, String zip) {
		this.id = id;
		this.ownerName = ownerName;
		this.DBAname = DBAname;
		this.street = street;
		this.city = city;
		this.state = state;
		this.zip = zip;
		
	}
	
	@Override
	public String toString() {
		return DBAname + " (ID: " + id + ")" + 
				"\n\tOwner: " + ownerName +
				"\n\tAddress: " + street + "; " + city + ", " + state + " " + zip;
	}
	
	
	@Override
	public boolean equals(Object obj) {
		if(obj instanceof Business) {
			Business other = (Business) obj;
			return id.equals(other.id) &&
					DBAname.equals(other.DBAname) &&
					ownerName.equals(other.ownerName) &&
					street.equals(other.street) &&
					city.equals(other.city) &&
					state.equals(other.state) &&
					zip.equals(other.zip);
		} else {
			return false;
		}
	}
	
	@Override
	public int compareTo(Business otherBus) {
		// TODO Auto-generated method stub
		return id.compareTo(otherBus.getId());
	}

}
