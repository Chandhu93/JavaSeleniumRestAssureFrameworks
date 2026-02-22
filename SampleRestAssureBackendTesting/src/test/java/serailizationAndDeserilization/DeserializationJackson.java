package serailizationAndDeserilization;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class DeserializationJackson {
	public static void main(String[] args) throws Exception {
		
		// JSON to java Object
		ObjectMapper objM = new ObjectMapper();
		Project pobj = objM.readValue(new File("./serialAndDeserialJackson.json"), Project.class);
		System.out.println(pobj.getProjectName());
		System.out.println(pobj.getTeamSize());
		System.out.println(pobj.getCreatedBy());
		System.out.println(pobj.getStatus());
	}
}
