import React from "react";
import { Box, Typography } from "@mui/material";

// Egyszerű fényesség-számítás RGB alapján
function getLuminance ( rgb )
{
	// rgb: "rgb(123, 45, 67)" vagy "#ff00aa"
	let r, g, b;

	if ( rgb.startsWith( "#" ) )
	{
		const hex = rgb.replace( "#", "" );
		r = parseInt( hex.substring( 0, 2 ), 16 );
		g = parseInt( hex.substring( 2, 4 ), 16 );
		b = parseInt( hex.substring( 4, 6 ), 16 );
	} else
	{
		const parts = rgb.replace( "rgb(", "" ).replace( ")", "" ).split( "," );
		r = parseInt( parts[0], 10 );
		g = parseInt( parts[1], 10 );
		b = parseInt( parts[2], 10 );
	}

	// W3C luminance formula
	return 0.299 * r + 0.587 * g + 0.114 * b;
}

export default function AppBox ( { name, startColor, endColor } )
{
	const lum = getLuminance( startColor );
	const textColor = lum < 140 ? "#fff" : "#000";

	return (
		<Box
			sx={{
				// width: 120,
				height: 400,
				borderRadius: 2,
				display: "flex",
				alignItems: "center",
				justifyContent: "center",
				background: `linear-gradient(135deg, ${startColor}, ${endColor})`,
				boxShadow: "0 2px 6px rgba(0,0,0,0.15)",
				userSelect: "none",
				// cursor: "pointer",
				// transition: "0.2s",
				// "&:hover": {
				// 	transform: "scale(1.03)",
				// 	boxShadow: "0 4px 10px rgba(0,0,0,0.25)"
				// }
			}}
		>
			<Typography
				variant="h5"
				sx={{
					color: textColor,
					fontWeight: 600,
					textShadow: "0 1px 2px rgba(0,0,0,0.3)"
				}}
			>
				{name}
			</Typography>
		</Box>
	);
}
