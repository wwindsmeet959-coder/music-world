.class public abstract LS2/g;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LS2/m;

.field public static final b:I

.field public static final c:I

.field public static final d:LV2/u;

.field public static final e:LV2/u;

.field public static final f:LV2/u;

.field public static final g:LV2/u;

.field public static final h:LV2/u;

.field public static final i:LV2/u;

.field public static final j:LV2/u;

.field public static final k:LV2/u;

.field public static final l:LV2/u;

.field public static final m:LV2/u;

.field public static final n:LV2/u;

.field public static final o:LV2/u;

.field public static final p:LV2/u;

.field public static final q:LV2/u;

.field public static final r:LV2/u;

.field public static final s:LV2/u;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v6, LS2/m;

    const-wide/16 v1, -0x1

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v0, v6

    invoke-direct/range {v0 .. v5}, LS2/m;-><init>(JLS2/m;LS2/e;I)V

    sput-object v6, LS2/g;->a:LS2/m;

    const-string v0, "kotlinx.coroutines.bufferedChannel.segmentSize"

    const/16 v1, 0x20

    const/4 v2, 0x0

    const/16 v3, 0xc

    invoke-static {v0, v1, v2, v2, v3}, LV2/a;->l(Ljava/lang/String;IIII)I

    move-result v0

    sput v0, LS2/g;->b:I

    const-string v0, "kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations"

    const/16 v1, 0x2710

    invoke-static {v0, v1, v2, v2, v3}, LV2/a;->l(Ljava/lang/String;IIII)I

    move-result v0

    sput v0, LS2/g;->c:I

    new-instance v0, LV2/u;

    const-string v1, "BUFFERED"

    invoke-direct {v0, v1, v2}, LV2/u;-><init>(Ljava/lang/String;I)V

    sput-object v0, LS2/g;->d:LV2/u;

    new-instance v0, LV2/u;

    const-string v1, "SHOULD_BUFFER"

    invoke-direct {v0, v1, v2}, LV2/u;-><init>(Ljava/lang/String;I)V

    sput-object v0, LS2/g;->e:LV2/u;

    new-instance v0, LV2/u;

    const-string v1, "S_RESUMING_BY_RCV"

    invoke-direct {v0, v1, v2}, LV2/u;-><init>(Ljava/lang/String;I)V

    sput-object v0, LS2/g;->f:LV2/u;

    new-instance v0, LV2/u;

    const-string v1, "RESUMING_BY_EB"

    invoke-direct {v0, v1, v2}, LV2/u;-><init>(Ljava/lang/String;I)V

    sput-object v0, LS2/g;->g:LV2/u;

    new-instance v0, LV2/u;

    const-string v1, "POISONED"

    invoke-direct {v0, v1, v2}, LV2/u;-><init>(Ljava/lang/String;I)V

    sput-object v0, LS2/g;->h:LV2/u;

    new-instance v0, LV2/u;

    const-string v1, "DONE_RCV"

    invoke-direct {v0, v1, v2}, LV2/u;-><init>(Ljava/lang/String;I)V

    sput-object v0, LS2/g;->i:LV2/u;

    new-instance v0, LV2/u;

    const-string v1, "INTERRUPTED_SEND"

    invoke-direct {v0, v1, v2}, LV2/u;-><init>(Ljava/lang/String;I)V

    sput-object v0, LS2/g;->j:LV2/u;

    new-instance v0, LV2/u;

    const-string v1, "INTERRUPTED_RCV"

    invoke-direct {v0, v1, v2}, LV2/u;-><init>(Ljava/lang/String;I)V

    sput-object v0, LS2/g;->k:LV2/u;

    new-instance v0, LV2/u;

    const-string v1, "CHANNEL_CLOSED"

    invoke-direct {v0, v1, v2}, LV2/u;-><init>(Ljava/lang/String;I)V

    sput-object v0, LS2/g;->l:LV2/u;

    new-instance v0, LV2/u;

    const-string v1, "SUSPEND"

    invoke-direct {v0, v1, v2}, LV2/u;-><init>(Ljava/lang/String;I)V

    sput-object v0, LS2/g;->m:LV2/u;

    new-instance v0, LV2/u;

    const-string v1, "SUSPEND_NO_WAITER"

    invoke-direct {v0, v1, v2}, LV2/u;-><init>(Ljava/lang/String;I)V

    sput-object v0, LS2/g;->n:LV2/u;

    new-instance v0, LV2/u;

    const-string v1, "FAILED"

    invoke-direct {v0, v1, v2}, LV2/u;-><init>(Ljava/lang/String;I)V

    sput-object v0, LS2/g;->o:LV2/u;

    new-instance v0, LV2/u;

    const-string v1, "NO_RECEIVE_RESULT"

    invoke-direct {v0, v1, v2}, LV2/u;-><init>(Ljava/lang/String;I)V

    sput-object v0, LS2/g;->p:LV2/u;

    new-instance v0, LV2/u;

    const-string v1, "CLOSE_HANDLER_CLOSED"

    invoke-direct {v0, v1, v2}, LV2/u;-><init>(Ljava/lang/String;I)V

    sput-object v0, LS2/g;->q:LV2/u;

    new-instance v0, LV2/u;

    const-string v1, "CLOSE_HANDLER_INVOKED"

    invoke-direct {v0, v1, v2}, LV2/u;-><init>(Ljava/lang/String;I)V

    sput-object v0, LS2/g;->r:LV2/u;

    new-instance v0, LV2/u;

    const-string v1, "NO_CLOSE_CAUSE"

    invoke-direct {v0, v1, v2}, LV2/u;-><init>(Ljava/lang/String;I)V

    sput-object v0, LS2/g;->s:LV2/u;

    return-void
.end method

.method public static final a(LQ2/f;Ljava/lang/Object;LD2/f;)Z
    .locals 0

    invoke-interface {p0, p1, p2}, LQ2/f;->d(Ljava/lang/Object;LD2/f;)LV2/u;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-interface {p0, p1}, LQ2/f;->v(Ljava/lang/Object;)V

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method
