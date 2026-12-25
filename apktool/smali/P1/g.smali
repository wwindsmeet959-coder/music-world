.class public final LP1/g;
.super Landroidx/lifecycle/N;
.source "SourceFile"


# static fields
.field public static final e:LP1/g;

.field public static final f:LP1/f;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LP1/g;

    invoke-direct {v0}, Landroidx/lifecycle/N;-><init>()V

    sput-object v0, LP1/g;->e:LP1/g;

    new-instance v0, LP1/f;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LP1/g;->f:LP1/f;

    return-void
.end method


# virtual methods
.method public final a(Landroidx/lifecycle/s;)V
    .locals 2

    instance-of v0, p1, Landroidx/lifecycle/e;

    if-eqz v0, :cond_0

    check-cast p1, Landroidx/lifecycle/e;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "owner"

    sget-object v1, LP1/g;->f:LP1/f;

    invoke-static {v0, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {p1, v1}, Landroidx/lifecycle/e;->i(Landroidx/lifecycle/t;)V

    invoke-interface {p1, v1}, Landroidx/lifecycle/e;->b(Landroidx/lifecycle/t;)V

    return-void

    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " must implement androidx.lifecycle.DefaultLifecycleObserver."

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final f()Landroidx/lifecycle/o;
    .locals 1

    sget-object v0, Landroidx/lifecycle/o;->h:Landroidx/lifecycle/o;

    return-object v0
.end method

.method public final i(Landroidx/lifecycle/s;)V
    .locals 0

    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    const-string v0, "coil.request.GlobalLifecycle"

    return-object v0
.end method
