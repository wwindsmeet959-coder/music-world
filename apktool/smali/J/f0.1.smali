.class public final LJ/f0;
.super LT/z;
.source "SourceFile"

# interfaces
.implements Landroid/os/Parcelable;
.implements LT/q;
.implements LJ/c0;
.implements LJ/X0;


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "LJ/f0;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public e:LJ/I0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LJ/e0;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LJ/e0;-><init>(I)V

    sput-object v0, LJ/f0;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>(F)V
    .locals 2

    invoke-direct {p0}, LT/z;-><init>()V

    new-instance v0, LJ/I0;

    invoke-direct {v0, p1}, LJ/I0;-><init>(F)V

    sget-object v1, LT/p;->a:LI0/h;

    invoke-virtual {v1}, LI0/h;->i()Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_0

    new-instance v1, LJ/I0;

    invoke-direct {v1, p1}, LJ/I0;-><init>(F)V

    const/4 p1, 0x1

    iput p1, v1, LT/A;->a:I

    iput-object v1, v0, LT/A;->b:LT/A;

    :cond_0
    iput-object v0, p0, LJ/f0;->e:LJ/I0;

    return-void
.end method


# virtual methods
.method public final a()LT/A;
    .locals 1

    iget-object v0, p0, LJ/f0;->e:LJ/I0;

    return-object v0
.end method

.method public final c()LJ/M0;
    .locals 1

    sget-object v0, LJ/W;->i:LJ/W;

    return-object v0
.end method

.method public final describeContents()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final f()F
    .locals 1

    iget-object v0, p0, LJ/f0;->e:LJ/I0;

    invoke-static {v0, p0}, LT/p;->t(LT/A;LT/y;)LT/A;

    move-result-object v0

    check-cast v0, LJ/I0;

    iget v0, v0, LJ/I0;->c:F

    return v0
.end method

.method public final g(LT/A;)V
    .locals 1

    const-string v0, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord"

    invoke-static {v0, p1}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast p1, LJ/I0;

    iput-object p1, p0, LJ/f0;->e:LJ/I0;

    return-void
.end method

.method public getValue()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, LJ/f0;->f()F

    move-result v0

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    return-object v0
.end method

.method public final h(LT/A;LT/A;LT/A;)LT/A;
    .locals 0

    move-object p1, p2

    check-cast p1, LJ/I0;

    check-cast p3, LJ/I0;

    iget p1, p1, LJ/I0;->c:F

    iget p3, p3, LJ/I0;->c:F

    cmpg-float p1, p1, p3

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    :goto_0
    return-object p2
.end method

.method public final i(F)V
    .locals 4

    iget-object v0, p0, LJ/f0;->e:LJ/I0;

    invoke-static {v0}, LT/p;->i(LT/A;)LT/A;

    move-result-object v0

    check-cast v0, LJ/I0;

    iget v1, v0, LJ/I0;->c:F

    cmpg-float v1, v1, p1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v1, p0, LJ/f0;->e:LJ/I0;

    sget-object v2, LT/p;->b:Ljava/lang/Object;

    monitor-enter v2

    :try_start_0
    invoke-static {}, LT/p;->k()LT/i;

    move-result-object v3

    invoke-static {v1, p0, v3, v0}, LT/p;->o(LT/A;LT/z;LT/i;LT/A;)LT/A;

    move-result-object v0

    check-cast v0, LJ/I0;

    iput p1, v0, LJ/I0;->c:F
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v2

    invoke-static {v3, p0}, LT/p;->n(LT/i;LT/y;)V

    :goto_0
    return-void

    :catchall_0
    move-exception p1

    monitor-exit v2

    throw p1
.end method

.method public setValue(Ljava/lang/Object;)V
    .locals 0

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    move-result p1

    invoke-virtual {p0, p1}, LJ/f0;->i(F)V

    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    iget-object v0, p0, LJ/f0;->e:LJ/I0;

    invoke-static {v0}, LT/p;->i(LT/A;)LT/A;

    move-result-object v0

    check-cast v0, LJ/I0;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "MutableFloatState(value="

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v0, v0, LJ/I0;->c:F

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v0, ")@"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 0

    invoke-virtual {p0}, LJ/f0;->f()F

    move-result p2

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeFloat(F)V

    return-void
.end method
