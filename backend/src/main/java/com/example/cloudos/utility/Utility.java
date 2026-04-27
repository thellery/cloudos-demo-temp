package com.example.cloudos.utility;

import java.awt.Color;
import java.util.Random;

public class Utility
{
	public static String colorToHex( Color color )
	{
		return String.format( "#%02x%02x%02x", color.getRed(), color.getGreen(), color.getBlue() );
	}

	public static Color colorFromHex( String hex )
	{
		if ( hex.startsWith( "#" ) )
		{
			hex = hex.substring( 1 );
		}
		if ( hex.length() != 6 )
		{
			throw new IllegalArgumentException( "Invalid hex color format. Must be #RRGGBB." );
		}
		int r = Integer.parseInt( hex.substring( 0, 2 ), 16 );
		int g = Integer.parseInt( hex.substring( 2, 4 ), 16 );
		int b = Integer.parseInt( hex.substring( 4, 6 ), 16 );
		return new Color( r, g, b );
	}

	public static Color colorFromRGB( int r, int g, int b )
	{
		if ( r < 0 || r > 255 || g < 0 || g > 255 || b < 0 || b > 255 )
		{
			throw new IllegalArgumentException( "RGB values must be between 0 and 255." );
		}
		return new Color( r, g, b );
	}

	public static Color colorFromRGB( String rgb )
	{
		if ( !rgb.startsWith( "rgb(" ) || !rgb.endsWith( ")" ) )
		{
			throw new IllegalArgumentException( "Invalid RGB string format. Must be in the format rgb(r,g,b)." );
		}
		String[] parts = rgb.substring( 4, rgb.length() - 1 ).split( "," );
		if ( parts.length != 3 )
		{
			throw new IllegalArgumentException( "Invalid RGB string format. Must contain exactly three values." );
		}
		try
		{
			int r = Integer.parseInt( parts[0].trim() );
			int g = Integer.parseInt( parts[1].trim() );
			int b = Integer.parseInt( parts[2].trim() );
			return colorFromRGB( r, g, b );
		}
		catch ( NumberFormatException e )
		{
			throw new IllegalArgumentException( "RGB values must be integers.", e );
		}
	}

	public static String colorToString( Color color )
	{
		return colorToHex( color );
	}

	public static Color colorFromString( String colorString )
	{
		if ( colorString.startsWith( "#" ) )
		{
			return colorFromHex( colorString );
		}
		else if ( colorString.startsWith( "rgb(" ) )
		{
			return colorFromRGB( colorString );
		}
		else
		{
			throw new IllegalArgumentException( "Unsupported color format: " + colorString );
		}
	}

	public static Color randomColor()
	{
		Random random = new Random();
		int r = random.nextInt( 256 ); // 0-255
		int g = random.nextInt( 256 ); // 0-255
		int b = random.nextInt( 256 ); // 0-255
		return new Color( r, g, b );
	}
}