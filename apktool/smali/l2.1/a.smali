.class public Ll2/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ln2/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ll2/a$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ln2/b<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field private volatile d:Ljava/lang/Object;

.field private final e:Ljava/lang/Object;

.field protected final f:Landroid/app/Activity;

.field private final g:Ln2/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ln2/b<",
            "Lh2/b;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/app/Activity;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Ll2/a;->e:Ljava/lang/Object;

    iput-object p1, p0, Ll2/a;->f:Landroid/app/Activity;

    new-instance v0, Ll2/b;

    check-cast p1, Lc/l;

    invoke-direct {v0, p1}, Ll2/b;-><init>(Lc/l;)V

    iput-object v0, p0, Ll2/a;->g:Ln2/b;

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, Ll2/a;->f:Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    move-result-object v0

    instance-of v0, v0, Ln2/b;

    if-nez v0, :cond_1

    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Hilt Activity must be attached to an @HiltAndroidApp Application. "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, Ll2/a;->f:Landroid/app/Activity;

    invoke-virtual {v2}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    const-class v3, Landroid/app/Application;

    invoke-virtual {v3, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    const-string v2, "Did you forget to specify your Application\'s class name in your manifest\'s <application />\'s android:name attribute?"

    goto :goto_0

    :cond_0
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Found: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v3, p0, Ll2/a;->f:Landroid/app/Activity;

    invoke-virtual {v3}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    :goto_0
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    iget-object v0, p0, Ll2/a;->g:Ln2/b;

    const-class v1, Ll2/a$a;

    invoke-static {v0, v1}, Lf2/a;->a(Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll2/a$a;

    check-cast v0, LT1/i;

    new-instance v1, LI0/h;

    iget-object v2, v0, LT1/i;->b:LT1/i;

    iget-object v0, v0, LT1/i;->a:LT1/l;

    const/16 v3, 0x8

    invoke-direct {v1, v0, v2, v3}, LI0/h;-><init>(LT1/l;LT1/i;I)V

    iget-object v0, p0, Ll2/a;->f:Landroid/app/Activity;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object v0, v1, LI0/h;->g:Ljava/lang/Object;

    iget-object v0, v1, LI0/h;->g:Ljava/lang/Object;

    check-cast v0, Landroid/app/Activity;

    const-class v2, Landroid/app/Activity;

    invoke-static {v0, v2}, Ld1/L;->e(Ljava/lang/Object;Ljava/lang/Class;)V

    new-instance v0, LT1/g;

    iget-object v2, v1, LI0/h;->e:Ljava/lang/Object;

    check-cast v2, LT1/l;

    iget-object v1, v1, LI0/h;->f:Ljava/lang/Object;

    check-cast v1, LT1/i;

    invoke-direct {v0, v2, v1}, LT1/g;-><init>(LT1/l;LT1/i;)V

    return-object v0
.end method

.method public final b()Ll2/f;
    .locals 1

    iget-object v0, p0, Ll2/a;->g:Ln2/b;

    check-cast v0, Ll2/b;

    invoke-virtual {v0}, Ll2/b;->c()Ll2/f;

    move-result-object v0

    return-object v0
.end method

.method public generatedComponent()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Ll2/a;->d:Ljava/lang/Object;

    if-nez v0, :cond_1

    iget-object v0, p0, Ll2/a;->e:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Ll2/a;->d:Ljava/lang/Object;

    if-nez v1, :cond_0

    invoke-virtual {p0}, Ll2/a;->a()Ljava/lang/Object;

    move-result-object v1

    iput-object v1, p0, Ll2/a;->d:Ljava/lang/Object;

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v0

    goto :goto_2

    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1

    :cond_1
    :goto_2
    iget-object v0, p0, Ll2/a;->d:Ljava/lang/Object;

    return-object v0
.end method
