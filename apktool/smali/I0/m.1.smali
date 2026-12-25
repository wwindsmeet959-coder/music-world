.class public final LI0/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LI0/k;


# instance fields
.field public final a:LI0/b;

.field public final b:LI0/D;

.field public final c:LA/A;

.field public final d:LI0/r;

.field public final e:LA/G;

.field public final f:LA/J;


# direct methods
.method public constructor <init>(LI0/b;LI0/c;)V
    .locals 4

    sget-object v0, LI0/n;->a:LA/A;

    new-instance v1, LI0/r;

    sget-object v2, LI0/n;->b:LI0/h;

    invoke-direct {v1, v2}, LI0/r;-><init>(LI0/h;)V

    new-instance v2, LA/G;

    const/4 v3, 0x4

    invoke-direct {v2, v3}, LA/G;-><init>(I)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LI0/m;->a:LI0/b;

    iput-object p2, p0, LI0/m;->b:LI0/D;

    iput-object v0, p0, LI0/m;->c:LA/A;

    iput-object v1, p0, LI0/m;->d:LI0/r;

    iput-object v2, p0, LI0/m;->e:LA/G;

    new-instance p1, LA/J;

    const/4 p2, 0x4

    invoke-direct {p1, p2, p0}, LA/J;-><init>(ILjava/lang/Object;)V

    iput-object p1, p0, LI0/m;->f:LA/J;

    return-void
.end method


# virtual methods
.method public final a(LI0/J;)LI0/M;
    .locals 5

    iget-object v0, p0, LI0/m;->c:LA/A;

    new-instance v1, LA/w;

    const/4 v2, 0x3

    invoke-direct {v1, p0, p1, v2}, LA/w;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    iget-object v2, v0, LA/A;->e:Ljava/lang/Object;

    check-cast v2, LI0/E;

    monitor-enter v2

    :try_start_0
    iget-object v3, v0, LA/A;->f:Ljava/lang/Object;

    check-cast v3, LH0/b;

    invoke-virtual {v3, p1}, LH0/b;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LI0/M;

    if-eqz v3, :cond_1

    invoke-interface {v3}, LI0/M;->b()Z

    move-result v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v4, :cond_0

    monitor-exit v2

    goto :goto_2

    :cond_0
    :try_start_1
    iget-object v3, v0, LA/A;->f:Ljava/lang/Object;

    check-cast v3, LH0/b;

    invoke-virtual {v3, p1}, LH0/b;->c(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LI0/M;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_4

    :cond_1
    :goto_0
    monitor-exit v2

    :try_start_2
    new-instance v2, LA/w;

    const/4 v3, 0x4

    invoke-direct {v2, v0, p1, v3}, LA/w;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v1, v2}, LA/w;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    move-object v3, v1

    check-cast v3, LI0/M;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    iget-object v1, v0, LA/A;->e:Ljava/lang/Object;

    check-cast v1, LI0/E;

    monitor-enter v1

    :try_start_3
    iget-object v2, v0, LA/A;->f:Ljava/lang/Object;

    check-cast v2, LH0/b;

    invoke-virtual {v2, p1}, LH0/b;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_2

    invoke-interface {v3}, LI0/M;->b()Z

    move-result v2

    if-eqz v2, :cond_2

    iget-object v0, v0, LA/A;->f:Ljava/lang/Object;

    check-cast v0, LH0/b;

    invoke-virtual {v0, p1, v3}, LH0/b;->b(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception p1

    goto :goto_3

    :cond_2
    :goto_1
    monitor-exit v1

    :goto_2
    return-object v3

    :goto_3
    monitor-exit v1

    throw p1

    :catch_0
    move-exception p1

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Could not load font"

    invoke-direct {v0, v1, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0

    :goto_4
    monitor-exit v2

    throw p1
.end method

.method public final b(LI0/l;LI0/y;II)LI0/M;
    .locals 7

    new-instance v6, LI0/J;

    iget-object v0, p0, LI0/m;->b:LI0/D;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-interface {v0, p2}, LI0/D;->a(LI0/y;)LI0/y;

    move-result-object v2

    iget-object p2, p0, LI0/m;->a:LI0/b;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v5, 0x0

    move-object v0, v6

    move-object v1, p1

    move v3, p3

    move v4, p4

    invoke-direct/range {v0 .. v5}, LI0/J;-><init>(LI0/l;LI0/y;IILjava/lang/Object;)V

    invoke-virtual {p0, v6}, LI0/m;->a(LI0/J;)LI0/M;

    move-result-object p1

    return-object p1
.end method
