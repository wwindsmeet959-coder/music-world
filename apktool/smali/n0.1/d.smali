.class public final Ln0/d;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public d:Ln0/e;

.field public e:J

.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ln0/e;

.field public h:I


# direct methods
.method public constructor <init>(Ln0/e;Lw2/c;)V
    .locals 0

    iput-object p1, p0, Ln0/d;->g:Ln0/e;

    invoke-direct {p0, p2}, Lw2/c;-><init>(Lu2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iput-object p1, p0, Ln0/d;->f:Ljava/lang/Object;

    iget p1, p0, Ln0/d;->h:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Ln0/d;->h:I

    iget-object p1, p0, Ln0/d;->g:Ln0/e;

    const-wide/16 v0, 0x0

    invoke-virtual {p1, v0, v1, p0}, Ln0/e;->L0(JLu2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
