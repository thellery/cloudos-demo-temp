import { Divider, Menu, MenuItem } from "@mui/material";
import AccountCircleIcon from "@mui/icons-material/AccountCircle";
import PersonIcon from "@mui/icons-material/Person";
import LogoutIcon from "@mui/icons-material/Logout";
import EditIcon from "@mui/icons-material/Edit";
import AppsIcon from "@mui/icons-material/Apps";
import TuneIcon from "@mui/icons-material/Tune";
import GroupsIcon from "@mui/icons-material/Groups";
import ScienceIcon from '@mui/icons-material/Science';
import { useSystem } from "../application/SystemContext";

const items = [
	{
		id: "account",
		name: "Account",
		icon: AccountCircleIcon
	},
	{
		id: "editor",
		name: "Editor",
		icon: EditIcon
	},
	// {
	// 	id: "settings",
	// 	name: "Settings",
	// 	icon: TuneIcon
	// },
	{
		id: "team",
		name: "Team",
		icon: GroupsIcon
	},
	{
		id: "logout",
		name: "Logout",
		icon: LogoutIcon
	}
];

export default function SystemMenu ( { anchorEl, open, onClose, onLogout } )
{
	const { actions } = useSystem();

	const handleReinitTestData = async () =>
	{
		await actions.reinitTestData();
		onClose();
		// We have to do it because menu data is cached in the client
		window.location.reload();
	};

	return (
		<Menu anchorEl={anchorEl} open={open} onClose={onClose}>

			{items.map( ( item ) =>
			{

				return (
					<MenuItem
						key={item.id}
						onClick={() =>
						{
							onClose();
							if ( item.id === 'logout' )
							{
								onLogout();
							}
							else
							{
								actions.openApp( 'system', item.id );
							}
						}}
					>
						<item.icon sx={{ mr: 1 }} />
						{item.name}
					</MenuItem>
				);
			} )}
			<Divider sx={{ my: 1 }} />

			<MenuItem onClick={handleReinitTestData}>
				<ScienceIcon sx={{ mr: 1 }} />
				Init Test Data
			</MenuItem>
		</Menu>
	);
}
