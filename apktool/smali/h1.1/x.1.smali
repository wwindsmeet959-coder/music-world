.class public final Lh1/x;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public synthetic d:Ljava/lang/Object;

.field public e:I

.field public final synthetic f:LG1/p;


# direct methods
.method public constructor <init>(LG1/p;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lh1/x;->f:LG1/p;

    invoke-direct {p0, p2}, Lw2/c;-><init>(Lu2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lh1/x;->d:Ljava/lang/Object;

    iget p1, p0, Lh1/x;->e:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lh1/x;->e:I

    iget-object p1, p0, Lh1/x;->f:LG1/p;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, LG1/p;->emit(Ljava/lang/Object;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
