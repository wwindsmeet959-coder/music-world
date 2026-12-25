.class public final LJ/I0;
.super LT/A;
.source "SourceFile"


# instance fields
.field public c:F


# direct methods
.method public constructor <init>(F)V
    .locals 0

    invoke-direct {p0}, LT/A;-><init>()V

    iput p1, p0, LJ/I0;->c:F

    return-void
.end method


# virtual methods
.method public final a(LT/A;)V
    .locals 1

    const-string v0, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord"

    invoke-static {v0, p1}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast p1, LJ/I0;

    iget p1, p1, LJ/I0;->c:F

    iput p1, p0, LJ/I0;->c:F

    return-void
.end method

.method public final b()LT/A;
    .locals 2

    new-instance v0, LJ/I0;

    iget v1, p0, LJ/I0;->c:F

    invoke-direct {v0, v1}, LJ/I0;-><init>(F)V

    return-object v0
.end method
