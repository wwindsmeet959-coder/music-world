.class public final Lv0/s;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public synthetic d:Ljava/lang/Object;

.field public final synthetic e:Lv0/t;

.field public f:I


# direct methods
.method public constructor <init>(Lv0/t;Lw2/c;)V
    .locals 0

    iput-object p1, p0, Lv0/s;->e:Lv0/t;

    invoke-direct {p0, p2}, Lw2/c;-><init>(Lu2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lv0/s;->d:Ljava/lang/Object;

    iget p1, p0, Lv0/s;->f:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lv0/s;->f:I

    iget-object p1, p0, Lv0/s;->e:Lv0/t;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, Lv0/t;->I(LA/g;Lw2/c;)V

    sget-object p1, Lv2/a;->d:Lv2/a;

    return-object p1
.end method
