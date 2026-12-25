.class public final Ln0/b;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public synthetic d:Ljava/lang/Object;

.field public final synthetic e:LI0/h;

.field public f:I


# direct methods
.method public constructor <init>(LI0/h;Lw2/c;)V
    .locals 0

    iput-object p1, p0, Ln0/b;->e:LI0/h;

    invoke-direct {p0, p2}, Lw2/c;-><init>(Lu2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iput-object p1, p0, Ln0/b;->d:Ljava/lang/Object;

    iget p1, p0, Ln0/b;->f:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Ln0/b;->f:I

    iget-object p1, p0, Ln0/b;->e:LI0/h;

    const-wide/16 v0, 0x0

    invoke-virtual {p1, v0, v1, p0}, LI0/h;->g(JLw2/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
