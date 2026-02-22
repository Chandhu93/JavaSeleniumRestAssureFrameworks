package serailizationAndDeserilization;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

// value order into file
@JsonPropertyOrder(value = {"createdBy", 
							"projectName", 
							"status",
							"teamSize"})

// ignore value into file
@JsonIgnoreProperties(value= {"teamSize"} , allowSetters = true)

class Project { 	//POJO class (Plain Old Java Object)
	private String projectName;
	@JsonProperty(value="created By")  // set the value into property
	private String createdBy;
	private int teamSize;
	private String status;

	private Project() { 
		// de-Serialization reading data from json file uses empty constructor to create object and 
		// uses getter() to set value
	}  

	public Project(String projectName, String createdBy, int teamSize, String status) {
		super();
		this.projectName = projectName;
		this.createdBy = createdBy;
		this.teamSize = teamSize;
		this.status = status;
	}

	public String getProjectName() 					{ return projectName; }
	public void setProjectName(String projectName) 	{ this.projectName = projectName; }

	public String getCreatedBy()				{ return createdBy; }
	public void setCreatedBy(String createdBy)	{ this.createdBy = createdBy; }

	public int getTeamSize() 				{ return teamSize; }
	public void setTeamSize(int teamSize) 	{ this.teamSize = teamSize; }

	public String getStatus() 				{ return status; }
	public void setStatus(String status) 	{ this.status = status; }
}

public class SerializationJackson {
	public static void main(String[] args) throws Exception {

		//  writing from Java Object to JSON file 
		Project pObj = new Project("IAF", "HariHaran", 0, "Created");
		ObjectMapper objM = new ObjectMapper();
		objM.writeValue(new File("./serialAndDeserialJackson.json"), pObj);
		System.out.println("=== END ===");
	}

}




















