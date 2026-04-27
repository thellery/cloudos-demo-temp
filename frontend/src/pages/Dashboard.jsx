import { DesktopProvider } from "../desktop/application/DesktopContext";
import { SystemProvider } from "../system/application/SystemContext";
import DashboardLoader from "../system/presentation/components/DashboardLoader";

export default function Dashboard ()
{
	return (
		<SystemProvider>
			<DesktopProvider>
				<DashboardLoader />
			</DesktopProvider>
		</SystemProvider>
	);
}