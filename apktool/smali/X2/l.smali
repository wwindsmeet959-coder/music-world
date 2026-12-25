.class public final LX2/l;
.super LQ2/s;
.source "SourceFile"


# static fields
.field public static final f:LX2/l;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LX2/l;

    invoke-direct {v0}, LQ2/s;-><init>()V

    sput-object v0, LX2/l;->f:LX2/l;

    return-void
.end method


# virtual methods
.method public final R(Lu2/i;Ljava/lang/Runnable;)V
    .locals 2

    sget-object p1, LX2/e;->g:LX2/e;

    const/4 v0, 0x1

    iget-object p1, p1, LX2/h;->f:LX2/c;

    const/4 v1, 0x0

    invoke-virtual {p1, p2, v0, v1}, LX2/c;->c(Ljava/lang/Runnable;ZZ)V

    return-void
.end method

.method public final S(Lu2/i;Ljava/lang/Runnable;)V
    .locals 1

    sget-object p1, LX2/e;->g:LX2/e;

    iget-object p1, p1, LX2/h;->f:LX2/c;

    const/4 v0, 0x1

    invoke-virtual {p1, p2, v0, v0}, LX2/c;->c(Ljava/lang/Runnable;ZZ)V

    return-void
.end method

.method public final U(ILjava/lang/String;)LQ2/s;
    .locals 1

    invoke-static {p1}, LV2/a;->c(I)V

    sget v0, LX2/k;->d:I

    if-lt p1, v0, :cond_1

    if-eqz p2, :cond_0

    new-instance p1, LV2/o;

    invoke-direct {p1, p0, p2}, LV2/o;-><init>(LQ2/s;Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    move-object p1, p0

    :goto_0
    return-object p1

    :cond_1
    invoke-super {p0, p1, p2}, LQ2/s;->U(ILjava/lang/String;)LQ2/s;

    move-result-object p1

    return-object p1
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    const-string v0, "Dispatchers.IO"

    return-object v0
.end method
