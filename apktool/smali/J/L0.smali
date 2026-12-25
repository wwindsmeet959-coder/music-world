.class public final LJ/L0;
.super LT/A;
.source "SourceFile"


# instance fields
.field public c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Ljava/lang/Object;)V
    .locals 0

    invoke-direct {p0}, LT/A;-><init>()V

    iput-object p1, p0, LJ/L0;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a(LT/A;)V
    .locals 1

    const-string v0, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord>"

    invoke-static {v0, p1}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast p1, LJ/L0;

    iget-object p1, p1, LJ/L0;->c:Ljava/lang/Object;

    iput-object p1, p0, LJ/L0;->c:Ljava/lang/Object;

    return-void
.end method

.method public final b()LT/A;
    .locals 2

    new-instance v0, LJ/L0;

    iget-object v1, p0, LJ/L0;->c:Ljava/lang/Object;

    invoke-direct {v0, v1}, LJ/L0;-><init>(Ljava/lang/Object;)V

    return-object v0
.end method
