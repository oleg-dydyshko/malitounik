package by.carkva_gazeta.malitounik.admin

import android.view.WindowManager
import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.lifecycle.viewmodel.compose.viewModel
import by.carkva_gazeta.malitounik.MainActivity
import by.carkva_gazeta.malitounik.R
import by.carkva_gazeta.malitounik.Settings

@Composable
fun DialogLogProgramy(
    viewModel: LogViewModel = viewModel(), onDismiss: () -> Unit
) {
    val context = LocalActivity.current as MainActivity
    context.window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
    LaunchedEffect(Unit) {
        viewModel.upDateLog(context)
    }
    Dialog(onDismissRequest = { onDismiss() }, DialogProperties(dismissOnClickOutside = false, dismissOnBackPress = false)) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            shape = RoundedCornerShape(10.dp),
        ) {
            Column(modifier = Modifier.background(MaterialTheme.colorScheme.background)) {
                Text(
                    text = stringResource(R.string.log).uppercase(), modifier = Modifier
                        .fillMaxWidth()
                        .background(MaterialTheme.colorScheme.onTertiary)
                        .padding(10.dp), fontSize = Settings.fontInterface.sp, color = MaterialTheme.colorScheme.onSecondary
                )
                Column(
                    modifier = Modifier
                        .weight(1f, false)
                        .padding(10.dp)
                        .verticalScroll(rememberScrollState())
                ) {
                    when {
                        viewModel.isUpdateLog -> {
                            LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
                        }

                        viewModel.isLogJob -> {
                            LinearProgressIndicator(modifier = Modifier.fillMaxWidth().padding(bottom = 10.dp), progress = {
                                (viewModel.itemListCount / viewModel.fullListCount).coerceIn(0f, 1f)
                            })
                            Text(
                                modifier = Modifier.clickable {
                                    Settings.vibrate()
                                    viewModel.checkFiles(context)
                                }, text = viewModel.logViewText, fontSize = Settings.fontInterface.sp, color = MaterialTheme.colorScheme.secondary, maxLines = 1, overflow = TextOverflow.Ellipsis
                            )
                        }

                        else -> {
                            Text(
                                modifier = Modifier.clickable {
                                    Settings.vibrate()
                                    viewModel.checkFiles(context)
                                }, text = viewModel.logViewText, fontSize = Settings.fontInterface.sp, color = MaterialTheme.colorScheme.secondary
                            )
                        }
                    }
                }
                if (viewModel.isLogJob) {
                    Row(
                        modifier = Modifier
                            .align(Alignment.End)
                            .padding(horizontal = 8.dp, vertical = 2.dp),
                        horizontalArrangement = Arrangement.End,
                    ) {
                        TextButton(
                            onClick = {
                                Settings.vibrate()
                                viewModel.onDismiss()
                                onDismiss()
                            }, shape = MaterialTheme.shapes.small
                        ) {
                            Icon(modifier = Modifier.padding(end = 5.dp), painter = painterResource(R.drawable.close), contentDescription = null)
                            Text(stringResource(R.string.cansel), fontSize = 18.sp)
                        }
                    }
                } else {
                    Row(
                        modifier = Modifier
                            .align(Alignment.End)
                            .padding(horizontal = 8.dp, vertical = 2.dp),
                        horizontalArrangement = Arrangement.End,
                    ) {
                        TextButton(
                            onClick = {
                                Settings.vibrate()
                                viewModel.onDismiss()
                                onDismiss()
                            }, shape = MaterialTheme.shapes.small
                        ) {
                            Icon(modifier = Modifier.padding(end = 5.dp), painter = painterResource(R.drawable.close), contentDescription = null)
                            Text(stringResource(R.string.close), fontSize = 18.sp)
                        }
                        TextButton(
                            onClick = {
                                Settings.vibrate()
                                viewModel.createAndSentFile(context)
                                onDismiss()
                            }, shape = MaterialTheme.shapes.small
                        ) {
                            Icon(modifier = Modifier.padding(end = 5.dp), painter = painterResource(R.drawable.check), contentDescription = null)
                            Text(stringResource(R.string.set_log), fontSize = 18.sp)
                        }
                    }
                }
            }
        }
    }
}