import { useState } from "react";
import { Avatar, IconButton, Menu, MenuItem, Tooltip, Typography, Box } from "@mui/material";
import AppIcon from "../../../assets/app-icon.png";
import AccountCircleIcon from "@mui/icons-material/AccountCircle";
import PersonIcon from "@mui/icons-material/Person";
import LogoutIcon from "@mui/icons-material/Logout";
import AppsIcon from "@mui/icons-material/Apps";
import DesktopMenu from "../../../desktop/presentation/DesktopMenu";
import { useAuth } from "../../application/AuthenticationContext";
import DesktopEditor from "../../../desktop/presentation/DesktopEditor";
import { useSystem } from "../../application/SystemContext";
import { useDesktop } from "../../../desktop/application/DesktopContext";
import AppBox from "../../../desktop/presentation/AppBox";
import AccountSettings from "../AccountSettings";
import SystemMenu from "../SystemMenu";
import TeamInfo from "../TeamInfo";

export default function DashboardContent ()
{
	const { state: systemState, actions: systemActions, helpers: systemHelpers } = useSystem();
	const { state: desktopState, helpers: desktopHelpers } = useDesktop();
	const [sysAnchorEl, setSysAnchorEl] = useState( null );
	const { user, logout } = useAuth();
	const [appsAnchorEl, setAppsAnchorEl] = useState( null );

	const appId = systemHelpers.getDesktopAppId();
	const app = desktopHelpers.getDesktopApp( appId );

	const open = Boolean( sysAnchorEl );

	const handleMenuOpen = ( event ) =>
	{
		setSysAnchorEl( event.currentTarget );
	};

	const handleMenuClose = () =>
	{
		setSysAnchorEl( null );
	};

	return (
		<Box sx={{ p: 0, m: 0, height: "100%", display: "flex", flexDirection: "column" }}>
			<Box
				sx={{
					display: "flex",
					alignItems: "center",
					justifyContent: "space-between",
					p: 0,
					height: { xs: 48, sm: 56 },
					borderBottom: "1px solid #eee"
				}}
			>
				<Box sx={{ display: "flex", alignItems: "center", gap: { xs: 1, sm: 1.5 } }}>
					<Avatar
						src={AppIcon}
						alt="Cloud OS"
						sx={{
							width: { xs: 56, sm: 56 },
							height: { xs: 56, sm: 56 }
						}}
						onClick={( e ) =>
						{
							const openableFolder = Object.values( desktopState.data.folders ).filter( f => f.apps.length > 0 );
							if ( openableFolder.length > 0 )
								setAppsAnchorEl( e.currentTarget );
						}}
					/>
					<Typography
						variant="h5"
						sx={{
							fontWeight: 600,
							fontSize: { xs: "1.1rem", sm: "1.5rem" }
						}}
					>
						Cloud OS
					</Typography>
				</Box>

				<DesktopMenu
					anchorEl={appsAnchorEl}
					open={Boolean( appsAnchorEl )}
					onClose={() => setAppsAnchorEl( null )}
				/>

				<Tooltip
					title={
						<Box>
							<Typography variant="subtitle2" sx={{ fontWeight: 600 }}>
								Cloud OS
							</Typography>
							<Typography variant="body2">{user?.fullName}</Typography>
							<Typography variant="body2" sx={{ opacity: 0.8 }}>
								{user.email}
							</Typography>
						</Box>
					}
					arrow
					placement="bottom-end"
				>
					<IconButton onClick={handleMenuOpen}>
						<Avatar sx={{ bgcolor: "#1976d2" }}>
							{user?.fullName?.charAt( 0 )}
						</Avatar>
					</IconButton>
				</Tooltip>

				<SystemMenu
					anchorEl={sysAnchorEl}
					open={Boolean( sysAnchorEl )}
					onClose={() => setSysAnchorEl( null )}
					onLogout={logout}
				/>
			</Box>

			{/* MAIN CONTENT */}
			<Box sx={{ p: 2, flexGrow: 1, minHeight: 0 }}>
				{systemHelpers.isSystemAppOpen( 'account' ) && <AccountSettings onLogout={logout} />}
				{systemHelpers.isSystemAppOpen( 'editor' ) && <DesktopEditor />}
				{systemHelpers.isSystemAppOpen( 'team' ) && <TeamInfo />}
				{!!app && <AppBox
					name={app.name}
					startColor={app.startColor}
					endColor={app.endColor}
				/>}
			</Box>
		</Box>
	);
}
