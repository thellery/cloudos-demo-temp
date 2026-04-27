import React, { useState } from "react";
import { IconButton, Tooltip } from "@mui/material";
import ContentCopyIcon from "@mui/icons-material/ContentCopy";
import CheckIcon from "@mui/icons-material/Check";

export default function CopyButton ( { text } )
{
	const [copied, setCopied] = useState( false );

	const handleCopy = async () =>
	{
		try
		{
			await navigator.clipboard.writeText( text );
			setCopied( true );
			setTimeout( () => setCopied( false ), 1000 );
		} catch ( err )
		{
			console.error( "Clipboard copy failed:", err );
		}
	};

	return (
		<Tooltip title={copied ? "Copied!" : "Copy"}>
			<IconButton size="small" onClick={handleCopy}>
				{copied ? (
					<CheckIcon fontSize="small" color="success" />
				) : (
					<ContentCopyIcon fontSize="small" />
				)}
			</IconButton>
		</Tooltip>
	);
}
