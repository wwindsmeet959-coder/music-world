.class public final LT/r;
.super LT/A;
.source "SourceFile"


# instance fields
.field public c:LN/c;

.field public d:I

.field public e:I


# direct methods
.method public constructor <init>(LN/c;)V
    .locals 0

    invoke-direct {p0}, LT/A;-><init>()V

    iput-object p1, p0, LT/r;->c:LN/c;

    return-void
.end method


# virtual methods
.method public final a(LT/A;)V
    .locals 2

    sget-object v0, LT/u;->a:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    const-string v1, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord.assign$lambda$0>"

    invoke-static {v1, p1}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    move-object v1, p1

    check-cast v1, LT/r;

    iget-object v1, v1, LT/r;->c:LN/c;

    iput-object v1, p0, LT/r;->c:LN/c;

    move-object v1, p1

    check-cast v1, LT/r;

    iget v1, v1, LT/r;->d:I

    iput v1, p0, LT/r;->d:I

    check-cast p1, LT/r;

    iget p1, p1, LT/r;->e:I

    iput p1, p0, LT/r;->e:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1
.end method

.method public final b()LT/A;
    .locals 2

    new-instance v0, LT/r;

    iget-object v1, p0, LT/r;->c:LN/c;

    invoke-direct {v0, v1}, LT/r;-><init>(LN/c;)V

    return-object v0
.end method
