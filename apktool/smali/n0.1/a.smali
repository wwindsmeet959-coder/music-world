.class public final Ln0/a;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public synthetic d:Ljava/lang/Object;

.field public final synthetic e:LI0/h;

.field public f:I


# direct methods
.method public constructor <init>(LI0/h;Lw2/c;)V
    .locals 0

    iput-object p1, p0, Ln0/a;->e:LI0/h;

    invoke-direct {p0, p2}, Lw2/c;-><init>(Lu2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    iput-object p1, p0, Ln0/a;->d:Ljava/lang/Object;

    iget p1, p0, Ln0/a;->f:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Ln0/a;->f:I

    const-wide/16 v3, 0x0

    iget-object v0, p0, Ln0/a;->e:LI0/h;

    const-wide/16 v1, 0x0

    move-object v5, p0

    invoke-virtual/range {v0 .. v5}, LI0/h;->f(JJLw2/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
