import React, { useEffect, useState } from "react";
import { Box, CircularProgress } from "@mui/material";

export default function LoadingOverlay ( { loading, delay = 150 } )
{
	const [visible, setVisible] = useState( false );

	useEffect( () =>
	{
		let timer;

		if ( loading )
		{
			timer = setTimeout( () => setVisible( true ), delay );
		} else
		{
			setVisible( false );
		}

		return () => clearTimeout( timer );
	}, [loading, delay] );

	if ( !visible ) return null;

	return (
		<Box
			sx={{
				position: "absolute",
				inset: 0,
				display: "flex",
				alignItems: "center",
				justifyContent: "center",
				bgcolor: "rgba(255,255,255,0.4)",
				backdropFilter: "blur(2px)",
				borderRadius: 1,
				zIndex: 2
			}}
		>
			<CircularProgress size={28} />
		</Box>
	);
}
