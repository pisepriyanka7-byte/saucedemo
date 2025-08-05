package config;

import java.io.InputStream;

import com.fasterxml.jackson.databind.ObjectMapper;

public class ConfigReader 
{
	public static RootConfig config;
	
	static {
		try {
			System.out.println("start");
			ObjectMapper mapper = new ObjectMapper();
			InputStream inputstream = ConfigReader.class.getClassLoader().getResourceAsStream("enviroment.json");
		   config = mapper.readValue(inputstream, RootConfig.class);
	       System.out.println("start");
		}
		catch(Exception e) {
			System.err.println("Failed to load the environment config");
			e.printStackTrace();
		}
	}
	public static EnvironmentConfig getActiveEnvironment() {
		String runtimeEnv=System.getProperty("env");
		String selectedEnv;
		if(runtimeEnv != null)
		{
			selectedEnv = runtimeEnv;
			System.out.println("Selected Env from Runtime");
		}
		else
		{
			selectedEnv = config.getActiveEnv();
			System.out.println("Selected ENV from Default");
		}
		
	
	
	return config.getEnvironments().get(selectedEnv);
	}
}