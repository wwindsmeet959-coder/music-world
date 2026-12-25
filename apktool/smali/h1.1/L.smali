.class public final Lh1/L;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/e;


# static fields
.field public static final e:Lh1/L;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lh1/L;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, LE2/m;-><init>(I)V

    sput-object v0, Lh1/L;->e:Lh1/L;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    check-cast p1, Lh1/S;

    check-cast p2, Ljava/lang/Throwable;

    const-string v0, "msg"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    if-nez p2, :cond_0

    new-instance p2, Ljava/util/concurrent/CancellationException;

    const-string v0, "DataStore scope was cancelled before updateData could complete"

    invoke-direct {p2, v0}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    :cond_0
    iget-object p1, p1, Lh1/S;->b:LQ2/n;

    new-instance v0, LQ2/p;

    const/4 v1, 0x0

    invoke-direct {v0, p2, v1}, LQ2/p;-><init>(Ljava/lang/Throwable;Z)V

    invoke-virtual {p1, v0}, LQ2/f0;->Q(Ljava/lang/Object;)Z

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
