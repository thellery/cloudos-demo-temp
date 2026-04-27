package com.example.cloudos;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.example.cloudos.model.Application;
import com.example.cloudos.model.ApplicationMenu;
import com.example.cloudos.model.ApplicationMenuItem;
import com.example.cloudos.model.User;
import com.example.cloudos.model.UserInvitation;
import com.example.cloudos.service.ApplicationService;
import com.example.cloudos.service.DesktopService;
import com.example.cloudos.service.UserInvitationService;
import com.example.cloudos.service.UserService;

@Component
public class CloudOsInitializator
	implements ApplicationRunner
{
	private static final Log log = LogFactory.getLog( CloudOsInitializator.class );

	private final UserService userService;
	private final UserInvitationService userInvitationService;
	private final ApplicationService applicationService;
	private final DesktopService desktopService;

	private final PasswordEncoder passwordEncoder;

	public CloudOsInitializator( UserService userService, PasswordEncoder passwordEncoder, ApplicationService applicationService, DesktopService desktopService, UserInvitationService userInvitationService )
	{
		super();
		this.userService = userService;
		this.passwordEncoder = passwordEncoder;
		this.applicationService = applicationService;
		this.desktopService = desktopService;
		this.userInvitationService = userInvitationService;
	}

	public List<String> getCategories()
	{
		return List.of( "Games", "Education", "Cooking", "Outdoors", "Lifestyle" );
	}

	public List<String> getCategoryApplications( String category )
	{
		return switch ( category )
		{
			case "Games" -> List.of( "Puzzle Quest", "Space Battle", "Island Survival", "Monster Catch", "Treasure Hunt", "Racing Drift", "Castle Defense", "Zombie Escape", "Magic Duel", "Dungeon Explorer" );
			case "Education" -> List.of( "World Facts Explorer", "Science Learning Hub", "History Timeline Viewer", "Planet Earth Guide", "Human Body Atlas", "Math Practice Studio", "Language Trainer App", "Space Knowledge Center", "Animal Encyclopedia App", "Daily Knowledge Bits" );
			case "Cooking" -> List.of( "Quick Recipe Finder", "Home Cooking Guide", "Meal Planner App", "Baking Master Recipes", "Healthy Cooking Studio", "Spice and Flavor Book", "Kitchen Timer and Tools", "Vegetarian Recipe Box", "Chef Skills Trainer", "Family Dinner Ideas" );
			case "Outdoors" -> List.of( "Workshop Tools Kit", "Fishing Tracker App", "Hiking Route Planner", "Car Maintenance Log", "DIY Project Manager", "Hunting Gear Guide", "Camping Checklist App", "Toolbox Inventory", "Bike Repair Helper", "Woodworking Planner" );
			case "Lifestyle" -> List.of( "Makeup Style Studio", "Fashion Outfit Planner", "Home Decoration Ideas", "Yoga and Wellness Guide", "Craft and Sewing Studio", "Beauty Routine Tracker", "Garden Care Helper", "Daily Mood Journal", "Skin Care Assistant", "Creative Hobby Ideas" );
			default -> List.of();
		};
	}

	@Override
	public void run( ApplicationArguments arguments ) throws Exception
	{
		createInitialData();
		createInitialData();
		System.out.println( "Initial data creation completed." );
	}

	public void run()
	{
		createInitialData();
		System.out.println( "Test data creation completed." );
	}

	protected void createInitialData()
	{
		List<User> users = createUsers();
		Map<String, List<Application>> applicationsByCategory = createApplications();
		createDesktopMenus( users, applicationsByCategory );
	}

	protected List<User> createUsers()
	{
		List<User> result = new ArrayList<>();

		User mainUser = createUser( "admin@gmail.com", "xx", "Tamás Páka", null );
		result.add( mainUser );

		for ( int i = 1; i <= 6; i++ )
		{
			String email = "user" + i + "@gmail.com";
			UserInvitation invitation = this.userInvitationService.getUserInvitation( mainUser.getId(), email );
			if ( invitation == null )
			{
				invitation = this.userInvitationService.createInvitation( mainUser.getId(), email );
				if ( log.isInfoEnabled() )
					log.info( "Initial user invitation created for email: " + email + " with id " + invitation.getId() );
			}
			if ( i <= 2 )
			{
				User user = createUser( email, "xx", "Invited User " + i, mainUser );
				result.add( user );
				if ( invitation.getStatus() == UserInvitation.Status.PENDING )
				{
					this.userInvitationService.acceptInvitation( invitation.getId(), user.getId() );
				}
			}
			else if ( i >= 5 )
			{
				this.userInvitationService.expireInvitation( invitation.getId() );
			}
		}

		return result;
	}

	protected User createUser( String email, String password, String name, User inviter )
	{
		User user = this.userService.getUserByEmail( email );
		if ( user == null )
		{
			user = this.userService.createUser( email, this.passwordEncoder.encode( password ), name, (inviter != null) ? inviter.getId() : null );
			if ( log.isInfoEnabled() )
				log.info( "Initial user created: " + user.getEmail() + " with id " + user.getId() );
		}
		return user;
	}

	protected Application createApplication( String name )
	{
		Application application = this.applicationService.getApplicationByName( name );
		if ( application == null )
		{
			application = this.applicationService.createApplication( name, null, null );
			if ( log.isInfoEnabled() )
				log.info( "Initial application created: " + application.getName() + " with id " + application.getId() );
		}
		return application;
	}

	protected Map<String, List<Application>> createApplications()
	{
		Map<String, List<Application>> grouped = new HashMap<>();

		for ( String category : getCategories() )
		{
			List<Application> applications = getCategoryApplications( category ).stream().map( this::createApplication ).toList();
			grouped.put( category, applications );
		}

		return grouped;
	}

	protected ApplicationMenu createApplicationMenu( User user, String name )
	{
		ApplicationMenu applicationMenu = this.desktopService.getApplicationMenuByName( user.getId(), name );
		if ( applicationMenu == null )
		{
			applicationMenu = this.desktopService.createApplicationMenu( user.getId(), name );
			if ( log.isInfoEnabled() )
				log.info( "Initial application menu created: " + applicationMenu.getName() + " with id " + applicationMenu.getId() );
		}
		return applicationMenu;
	}

	protected ApplicationMenuItem createApplicationMenuItem( User user, ApplicationMenu menu, Application application )
	{
		ApplicationMenuItem applicationItem = this.desktopService.getApplicationMenuItem( user.getId(), application.getId() );
		if ( applicationItem == null )
		{
			applicationItem = this.desktopService.createApplicationMenuItem( menu.getId(), application.getId() );
			if ( log.isInfoEnabled() )
				log.info( "Initial application menu item created for user " + user.getEmail() + ": " + application.getName() + " with id " + applicationItem.getId() );
		}
		return applicationItem;
	}

	protected void createDesktopMenus( List<User> users, Map<String, List<Application>> applicationsByCategory )
	{
		for ( User user : users )
		{
			for ( Map.Entry<String, List<Application>> entry : applicationsByCategory.entrySet() )
			{
				String category = entry.getKey();
				ApplicationMenu menu = createApplicationMenu( user, category );
				for ( int i = 0; i < 5; i++ )
				{
					Application application = entry.getValue().get( i );
					createApplicationMenuItem( user, menu, application );
				}
			}
		}
	}

}