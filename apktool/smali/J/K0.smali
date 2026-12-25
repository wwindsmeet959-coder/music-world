.class public final LJ/K0;
.super LT/A;
.source "SourceFile"


# instance fields
.field public c:J


# direct methods
.method public constructor <init>(J)V
    .locals 0

    invoke-direct {p0}, LT/A;-><init>()V

    iput-wide p1, p0, LJ/K0;->c:J

    return-void
.end method


# virtual methods
.method public final a(LT/A;)V
    .locals 2

    const-string v0, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord"

    invoke-static {v0, p1}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast p1, LJ/K0;

    iget-wide v0, p1, LJ/K0;->c:J

    iput-wide v0, p0, LJ/K0;->c:J

    return-void
.end method

.method public final b()LT/A;
    .locals 3

    new-instance v0, LJ/K0;

    iget-wide v1, p0, LJ/K0;->c:J

    invoke-direct {v0, v1, v2}, LJ/K0;-><init>(J)V

    return-object v0
.end method
