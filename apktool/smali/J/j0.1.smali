.class public final LJ/j0;
.super LT/z;
.source "SourceFile"

# interfaces
.implements Landroid/os/Parcelable;
.implements LT/q;


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "LJ/j0;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final e:LJ/M0;

.field public f:LJ/L0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LJ/i0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LJ/j0;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;LJ/M0;)V
    .locals 2

    invoke-direct {p0}, LT/z;-><init>()V

    iput-object p2, p0, LJ/j0;->e:LJ/M0;

    new-instance p2, LJ/L0;

    invoke-direct {p2, p1}, LJ/L0;-><init>(Ljava/lang/Object;)V

    sget-object v0, LT/p;->a:LI0/h;

    invoke-virtual {v0}, LI0/h;->i()Ljava/lang/Object;

    move-result-object v0

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    new-instance v0, LJ/L0;

    invoke-direct {v0, p1}, LJ/L0;-><init>(Ljava/lang/Object;)V

    iput v1, v0, LT/A;->a:I

    iput-object v0, p2, LT/A;->b:LT/A;

    :cond_1
    iput-object p2, p0, LJ/j0;->f:LJ/L0;

    return-void
.end method


# virtual methods
.method public final a()LT/A;
    .locals 1

    iget-object v0, p0, LJ/j0;->f:LJ/L0;

    return-object v0
.end method

.method public final c()LJ/M0;
    .locals 1

    iget-object v0, p0, LJ/j0;->e:LJ/M0;

    return-object v0
.end method

.method public final describeContents()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final g(LT/A;)V
    .locals 1

    const-string v0, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>"

    invoke-static {v0, p1}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast p1, LJ/L0;

    iput-object p1, p0, LJ/j0;->f:LJ/L0;

    return-void
.end method

.method public final getValue()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LJ/j0;->f:LJ/L0;

    invoke-static {v0, p0}, LT/p;->t(LT/A;LT/y;)LT/A;

    move-result-object v0

    check-cast v0, LJ/L0;

    iget-object v0, v0, LJ/L0;->c:Ljava/lang/Object;

    return-object v0
.end method

.method public final h(LT/A;LT/A;LT/A;)LT/A;
    .locals 1

    check-cast p1, LJ/L0;

    move-object p1, p2

    check-cast p1, LJ/L0;

    check-cast p3, LJ/L0;

    iget-object p1, p1, LJ/L0;->c:Ljava/lang/Object;

    iget-object p3, p3, LJ/L0;->c:Ljava/lang/Object;

    iget-object v0, p0, LJ/j0;->e:LJ/M0;

    invoke-interface {v0, p1, p3}, LJ/M0;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    :goto_0
    return-object p2
.end method

.method public final setValue(Ljava/lang/Object;)V
    .locals 4

    iget-object v0, p0, LJ/j0;->f:LJ/L0;

    invoke-static {v0}, LT/p;->i(LT/A;)LT/A;

    move-result-object v0

    check-cast v0, LJ/L0;

    iget-object v1, p0, LJ/j0;->e:LJ/M0;

    iget-object v2, v0, LJ/L0;->c:Ljava/lang/Object;

    invoke-interface {v1, v2, p1}, LJ/M0;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    iget-object v1, p0, LJ/j0;->f:LJ/L0;

    sget-object v2, LT/p;->b:Ljava/lang/Object;

    monitor-enter v2

    :try_start_0
    invoke-static {}, LT/p;->k()LT/i;

    move-result-object v3

    invoke-static {v1, p0, v3, v0}, LT/p;->o(LT/A;LT/z;LT/i;LT/A;)LT/A;

    move-result-object v0

    check-cast v0, LJ/L0;

    iput-object p1, v0, LJ/L0;->c:Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v2

    invoke-static {v3, p0}, LT/p;->n(LT/i;LT/y;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    monitor-exit v2

    throw p1

    :cond_0
    :goto_0
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    iget-object v0, p0, LJ/j0;->f:LJ/L0;

    invoke-static {v0}, LT/p;->i(LT/A;)LT/A;

    move-result-object v0

    check-cast v0, LJ/L0;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "MutableState(value="

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v0, v0, LJ/L0;->c:Ljava/lang/Object;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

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
    .locals 1

    invoke-virtual {p0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object p2

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeValue(Ljava/lang/Object;)V

    sget-object p2, LJ/W;->f:LJ/W;

    iget-object v0, p0, LJ/j0;->e:LJ/M0;

    invoke-static {v0, p2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_0

    const/4 p2, 0x0

    goto :goto_0

    :cond_0
    sget-object p2, LJ/W;->i:LJ/W;

    invoke-static {v0, p2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_1

    const/4 p2, 0x1

    goto :goto_0

    :cond_1
    sget-object p2, LJ/W;->g:LJ/W;

    invoke-static {v0, p2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_2

    const/4 p2, 0x2

    :goto_0
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    return-void

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Only known types of MutableState\'s SnapshotMutationPolicy are supported"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
