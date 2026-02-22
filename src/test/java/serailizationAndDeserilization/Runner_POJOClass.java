package serailizationAndDeserilization;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

class Project1 {

	private String projectName;
	private String projectStatus;
	private int teamSize;
	private List<String> teamMember;
	private ProjectManager projectManager; 
	//for project manager we have created new pojo class for initlization b/c pm has two fields to take

	public Project1() {	}	//Empty Constructor for de-Serialization.
	
	public Project1(String projectName, String projectStatus, int teamSize, List<String> teamMember,
			ProjectManager projectManager) {
		super();
		this.projectName = projectName;
		this.projectStatus = projectStatus;
		this.teamSize = teamSize;
		this.teamMember = teamMember;
		this.projectManager = projectManager;
	}

	public void setProjectName(String projectName)	{ this.projectName = projectName; }
	public String getProjectName() 					{ return projectName;	}

	public void setProjectStatus(String projectStatus)	{ this.projectStatus = projectStatus;	}
	public String getProjectStatus() 					{ return projectStatus;	}

	public void setTeamSize(int teamSize) 	{ this.teamSize = teamSize;	}
	public int getTeamSize() 				{ return teamSize;	}

	public void setTeamMember(List<String> teamMember)	{ this.teamMember = teamMember;	}
	public List<String> getTeamMember() 				{ return teamMember;	}

	public void setProjectManager(ProjectManager projectManager) { this.projectManager = projectManager;	}
	public ProjectManager getProjectManager() { return projectManager; }
}


class ProjectManager {

	private String name;
	private String empId;
	
	public ProjectManager() {	} // de-Seralization 

	public ProjectManager(String name, String empId) {
		super();
		this.name = name;
		this.empId = empId;
	}
	
	public void setName(String name){ this.name = name;	}
	public String getName() 		{ return name; 	}

	public void setEmpId(String empId)	{ this.empId = empId;	}
	public String getEmpId() 			{ return empId;	}

}

public class Runner_POJOClass {
	public static void main(String[] args) throws StreamWriteException, DatabindException, IOException {
		List<String> lst = new ArrayList<String> ();
		lst.add("A");
		lst.add("B");
		lst.add("C");
		
		ProjectManager pm = new ProjectManager("X", "Y");
		Project1 pObj = new Project1("Chandhu", "created", 0, lst, pm);
		
		ObjectMapper objM = new ObjectMapper();
		objM.writeValue(new File("./Runner.json"), pObj);
		
	}
}




