




public class AssetEvent {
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
	
	

	
	
//	public static String getLocalDateTime(String localDateString) {
//	    
//
//	    // yyyy-MM-dd (2025-12-15)
//	    try {
//	        return (String) LocalDate.parse(localDateString, 
//	            DateTimeFormatter.ofPattern("yyyy-MM-dd")).atStartOfDay();
//	    } catch (Exception e) { }
//
//	    // yyyy/MM/dd HH:mm:ss a (e.g. 2026/03/12 07:09:35 PM)
//	    try {
//	        return LocalDateTime.parse(localDateString, 
//	            DateTimeFormatter.ofPattern("yyyy/MM/dd hh:mm:ss a"));
//	    } catch (Exception e) { }
//
//	    throw new IllegalArgumentException("Unable to parse date: " + localDateString);
//	}
	
	@Override
	public String toString() {
		return "AssetEvent: " +
	            "eventTime=" + eventTime +
	            ", assetUid='" + assetUid + ',' +
	            ", publishingDepartment='" + publishingDepartment + ',' +
	            ", name='" + name + ',' +
	            ", accessType='" + accessType + ',' +
	            ", assetType='" + assetType + ',' +
	            ", accessCount=" + accessCount +
	            ", department='" + department + ',' +
	            ", dataAsOf=" + dataAsOf +
	            ", dataLoadedAt=" + dataLoadedAt;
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
        
//		public Builder eventTime(LocalDateTime value) {
//			eventTime = AssetEvent.getLocalDateTime(value);
//			return this;
//		}
        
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
        
        
        @Override
    	public boolean equals(Object obj) {
    		return (obj instanceof AssetEvent otherAssetEvent
    				&& this.equals(otherAssetEvent.assetUid));
    			
        }
        
    	
        
//        private void validate() {
//            List<String> errors = new ArrayList<>();
//            
//            if (eventTime == null)
//                errors.add("eventTime is missing");
//            if (assetUid == null || assetUid.isEmpty())
//                errors.add("assetUid is missing");
//            if (publishingDepartment == null)
//                errors.add("publishingDepartment is missing");
//            if (name == null || name.isEmpty())
//                errors.add("name is missing");
//            if (accessType == null || accessType.isEmpty())
//                errors.add("accessType is missing");
//            if (assetType == null || assetType.isEmpty())
//                errors.add("assetType is missing");
//            if (accessCount < 0)
//                errors.add("accessCount is invalid: " + accessCount);
//            if (department == null)
//                errors.add("department is missing");
//            if (dataAsOf == null)
//                errors.add("dataAsOf is missing");
//            if (dataLoadedAt == null)
//                errors.add("dataLoadedAt is missing");
//            
//            if (!errors.isEmpty()) {
//                throw new IllegalStateException("AssetEvent validation failed: " + errors);
//            }
//        }
        
		
	}

}

