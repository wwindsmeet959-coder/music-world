.class public final LI1/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Closeable;


# instance fields
.field public final d:LI1/d;

.field public e:Z

.field public final synthetic f:LI1/h;


# direct methods
.method public constructor <init>(LI1/h;LI1/d;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LI1/e;->f:LI1/h;

    iput-object p2, p0, LI1/e;->d:LI1/d;

    return-void
.end method


# virtual methods
.method public final close()V
    .locals 3

    iget-boolean v0, p0, LI1/e;->e:Z

    if-nez v0, :cond_1

    const/4 v0, 0x1

    iput-boolean v0, p0, LI1/e;->e:Z

    iget-object v0, p0, LI1/e;->f:LI1/h;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, LI1/e;->d:LI1/d;

    iget v2, v1, LI1/d;->h:I

    add-int/lit8 v2, v2, -0x1

    iput v2, v1, LI1/d;->h:I

    if-nez v2, :cond_0

    iget-boolean v2, v1, LI1/d;->f:Z

    if-eqz v2, :cond_0

    sget-object v2, LI1/h;->t:LN2/l;

    invoke-virtual {v0, v1}, LI1/h;->A(LI1/d;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_0
    monitor-exit v0

    goto :goto_0

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1

    :cond_1
    :goto_0
    return-void
.end method
