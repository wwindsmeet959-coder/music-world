.class public final LY1/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LY1/j;


# static fields
.field public static final g:LY1/l;


# instance fields
.field public final d:Ljava/lang/Object;

.field public volatile e:LY1/j;

.field public f:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LY1/l;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LY1/l;-><init>(I)V

    sput-object v0, LY1/m;->g:LY1/l;

    return-void
.end method

.method public constructor <init>(LY1/j;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LY1/m;->d:Ljava/lang/Object;

    iput-object p1, p0, LY1/m;->e:LY1/j;

    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, LY1/m;->e:LY1/j;

    sget-object v1, LY1/m;->g:LY1/l;

    if-eq v0, v1, :cond_1

    iget-object v0, p0, LY1/m;->d:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v2, p0, LY1/m;->e:LY1/j;

    if-eq v2, v1, :cond_0

    iget-object v2, p0, LY1/m;->e:LY1/j;

    invoke-interface {v2}, LY1/j;->get()Ljava/lang/Object;

    move-result-object v2

    iput-object v2, p0, LY1/m;->f:Ljava/lang/Object;

    iput-object v1, p0, LY1/m;->e:LY1/j;

    monitor-exit v0

    return-object v2

    :catchall_0
    move-exception v1

    goto :goto_0

    :cond_0
    monitor-exit v0

    goto :goto_1

    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1

    :cond_1
    :goto_1
    iget-object v0, p0, LY1/m;->f:Ljava/lang/Object;

    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    iget-object v0, p0, LY1/m;->e:LY1/j;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Suppliers.memoize("

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object v2, LY1/m;->g:LY1/l;

    if-ne v0, v2, :cond_0

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "<supplier that returned "

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, LY1/m;->f:Ljava/lang/Object;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ">"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    :cond_0
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
