.class public final Ll2/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ln2/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ll2/g$a;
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
.field private final d:Landroid/app/Service;

.field private e:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroid/app/Service;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ll2/g;->d:Landroid/app/Service;

    return-void
.end method

.method private a()Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, Ll2/g;->d:Landroid/app/Service;

    invoke-virtual {v0}, Landroid/app/Service;->getApplication()Landroid/app/Application;

    move-result-object v0

    instance-of v1, v0, Ln2/b;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    filled-new-array {v2}, [Ljava/lang/Object;

    move-result-object v2

    const-string v3, "Hilt service must be attached to an @HiltAndroidApp Application. Found: %s"

    invoke-static {v1, v3, v2}, Ln2/c;->b(ZLjava/lang/String;[Ljava/lang/Object;)V

    const-class v1, Ll2/g$a;

    invoke-static {v0, v1}, Lf2/a;->a(Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll2/g$a;

    check-cast v0, LT1/l;

    new-instance v1, LA/A;

    iget-object v0, v0, LT1/l;->b:LT1/l;

    const/16 v2, 0x9

    invoke-direct {v1, v0, v2}, LA/A;-><init>(LT1/l;I)V

    iget-object v0, p0, Ll2/g;->d:Landroid/app/Service;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object v0, v1, LA/A;->f:Ljava/lang/Object;

    iget-object v0, v1, LA/A;->f:Ljava/lang/Object;

    check-cast v0, Landroid/app/Service;

    const-class v2, Landroid/app/Service;

    invoke-static {v0, v2}, Ld1/L;->e(Ljava/lang/Object;Ljava/lang/Class;)V

    new-instance v0, LT1/j;

    iget-object v1, v1, LA/A;->e:Ljava/lang/Object;

    check-cast v1, LT1/l;

    invoke-direct {v0, v1}, LT1/j;-><init>(LT1/l;)V

    return-object v0
.end method


# virtual methods
.method public generatedComponent()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Ll2/g;->e:Ljava/lang/Object;

    if-nez v0, :cond_0

    invoke-direct {p0}, Ll2/g;->a()Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Ll2/g;->e:Ljava/lang/Object;

    :cond_0
    iget-object v0, p0, Ll2/g;->e:Ljava/lang/Object;

    return-object v0
.end method
