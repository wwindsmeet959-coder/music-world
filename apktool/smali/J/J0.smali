.class public final LJ/J0;
.super LT/A;
.source "SourceFile"


# instance fields
.field public c:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    invoke-direct {p0}, LT/A;-><init>()V

    iput p1, p0, LJ/J0;->c:I

    return-void
.end method


# virtual methods
.method public final a(LT/A;)V
    .locals 1

    const-string v0, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord"

    invoke-static {v0, p1}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast p1, LJ/J0;

    iget p1, p1, LJ/J0;->c:I

    iput p1, p0, LJ/J0;->c:I

    return-void
.end method

.method public final b()LT/A;
    .locals 2

    new-instance v0, LJ/J0;

    iget v1, p0, LJ/J0;->c:I

    invoke-direct {v0, v1}, LJ/J0;-><init>(I)V

    return-object v0
.end method
