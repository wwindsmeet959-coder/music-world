.class public final Lr/q0;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public d:LE2/v;

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:Lr/w0;

.field public g:I


# direct methods
.method public constructor <init>(Lr/w0;Lw2/c;)V
    .locals 0

    iput-object p1, p0, Lr/q0;->f:Lr/w0;

    invoke-direct {p0, p2}, Lw2/c;-><init>(Lu2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iput-object p1, p0, Lr/q0;->e:Ljava/lang/Object;

    iget p1, p0, Lr/q0;->g:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lr/q0;->g:I

    iget-object p1, p0, Lr/q0;->f:Lr/w0;

    const-wide/16 v0, 0x0

    invoke-virtual {p1, v0, v1, p0}, Lr/w0;->b(JLw2/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
