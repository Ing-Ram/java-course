



public class AssetEvent implements Comparable<AssetEvent>{
	private String eventTime;
    private String assetUid;
    private String publishingDepartment;
    private String name;
    private String accessType;
    private String assetType;
    private String accessCount;
    private String department;
    private String dataAsOf;
    private String dataLoadedAt;

    public AssetEvent(Builder builder) {
    	this.eventTime = builder.eventTime;
    	this.assetUid = builder.assetUid;
    	this.publishingDepartment = builder.publishingDepartment;
    	this.name = builder.name;
    	this.accessType = builder.accessType;
    	this.assetType = builder.assetType;
    	this.accessCount = builder.accessCount;
    	this.department = builder.department;
    	this.dataAsOf = builder.dataAsOf;
    	this.dataLoadedAt = builder.dataLoadedAt;
        
    }

	public String getPublishingDepartment() {
		return publishingDepartment;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getName() {
		return name;
	}

	public String getAccessType() {
		return accessType;
	}



	public String getAssetType() {
		return assetType;
	}



	public String getAccessCount() {
		return accessCount;
	}

	public String getDepartment() {
		return department;
	}



	public String getDataAsOf() {
		return dataAsOf;
	}



	public String getDataLoadedAt() {
		return dataLoadedAt;
	}

	

	public String getEventTime() {
		return eventTime;
	}



	public String getAssetUid() {
		return assetUid;
	}
	
	@Override
 	public boolean equals(Object obj) {
 		
		    return (obj instanceof AssetEvent other)
 			       && this.assetUid != null
 			       && this.assetUid.equals(other.assetUid);
 			
     }
	
	@Override
	public int compareTo(AssetEvent other) {
		// TODO Auto-generated method stub
		if (this.publishingDepartment == null && other.publishingDepartment == null) 
			return 0;
	    
		if (this.publishingDepartment == null) 
	    	return 1;   // nulls sort last
	    
	    if (other.publishingDepartment == null) 
	    	return -1;
		
		return this.publishingDepartment.compareTo(other.publishingDepartment);
	}
	
	

	
	@Override
	public String toString() {
		return "SF AssetEvent: " +
	            "eventTime=" + eventTime +
	            ", assetUid='" + assetUid + ',' +
	            ", publishingDepartment='" + publishingDepartment + ',' +
	            ", name='" + name + ',' +
	            ", accessType='" + accessType + ',' +
	            ", assetType='" + assetType + ',' +
	            ", accessCount=" + accessCount +
	            ", department='" + department + ',' +
	            ", dataAsOf=" + dataAsOf +
	            ", dataLoadedAt=" + dataLoadedAt + "\n";
	}
	
	public static class Builder {
		
		
		
		private String eventTime;
		private String assetUid;
        private String publishingDepartment;
        private String name;
        private String accessType;
        private String assetType;
        private String accessCount;
        private String department;
        private String dataAsOf;
        private String dataLoadedAt;
        
        public Builder() {}
        
        public Builder eventTime(String value) {
        	eventTime = value;
        	return this;
        }
        

        
        public Builder assetUid(String id) {
        	assetUid = id;
        	return this;
        }
        
        public Builder name(String value) {
        	name = value;
        	return this;
        }
        
        public Builder publishingDepartment(String value) {
        	publishingDepartment = value;
        	return this;
        }
        
        public Builder accessType(String value) {
        	accessType = value;
        	return this;
        }
        
        public Builder assetType(String value) {
        	assetType = value;
        	return this;
        }
        
        public Builder accessCount(String value) {
        	accessCount = value;
        	return this;
        }
        
        public Builder department(String value) {
        	department = value;
        	return this;
        }
        
        public Builder dataAsOf(String value) {
        	dataAsOf = value;
        	return this;
        }
        
        public Builder dataLoadedAt(String value) {
        	dataLoadedAt = value;
        	return this;
        }
        
        public AssetEvent build() {
        	return new AssetEvent(this);
        	
        }
        
        
       
        
	}



}
