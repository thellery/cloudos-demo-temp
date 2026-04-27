import React from "react";
import { Popover, Box, Accordion, AccordionSummary, AccordionDetails, Typography } from "@mui/material";
import ExpandMoreIcon from "@mui/icons-material/ExpandMore";
import FolderIcon from "@mui/icons-material/Folder";
import AppMenuItem from "./components/AppMenuItem";
import { useDesktop } from "../application/DesktopContext";
import { useSystem } from "../../system/application/SystemContext";

export default function DesktopMenu ( { anchorEl, open, onClose } )
{
	const { state } = useDesktop();
	const { actions } = useSystem();
	const { data } = state;

	const [expanded, setExpanded] = React.useState( false );

	const handleChange = ( folderId, hasApps ) => ( event, isExpanded ) =>
	{
		if ( !hasApps ) return;
		setExpanded( isExpanded ? folderId : false );
	};

	return (
		<Popover
			anchorEl={anchorEl}
			open={open}
			onClose={onClose}
			anchorOrigin={{ vertical: "bottom", horizontal: "left" }}
			transformOrigin={{ vertical: "top", horizontal: "left" }}
			PaperProps={{ sx: { width: 280, p: 1 } }}
		>
			<Box sx={{ maxHeight: 500, overflowY: "auto" }}>
				{data.folderOrder
					.filter( folderId => data.folders[folderId].apps.length > 0 )
					.map( ( folderId ) =>
					{
						const folder = data.folders[folderId];
						const apps = folder.apps.map( ( id ) => data.apps[id] );
						const hasApps = apps.length > 0;

						return (
							<Accordion
								key={folderId}
								expanded={expanded === folderId}
								onChange={handleChange( folderId, hasApps )}
								disableGutters
								square
								sx={{
									"&:before": { display: "none" },
									opacity: hasApps ? 1 : 0.4
								}}
							>
								<AccordionSummary expandIcon={hasApps ? <ExpandMoreIcon /> : null}>
									<FolderIcon fontSize="small" style={{ marginRight: 8 }} />
									<Typography>{folder.name}</Typography>
								</AccordionSummary>

								<AccordionDetails sx={{ pl: 4 }}>
									{apps.map( ( app ) => (
										<AppMenuItem key={app.id} app={app} onClose={onClose} />
									) )}
								</AccordionDetails>
							</Accordion>
						);
					} )}
			</Box>
		</Popover>
	);
}
