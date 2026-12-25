.class public final Lv0/x0;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public synthetic d:Ljava/lang/Object;

.field public e:I


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lv0/x0;->d:Ljava/lang/Object;

    iget p1, p0, Lv0/x0;->e:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lv0/x0;->e:I

    const/4 p1, 0x0

    invoke-static {p1, p1, p0}, Lv0/y0;->b(Lu0/f0;LA/g;Lw2/c;)V

    sget-object p1, Lv2/a;->d:Lv2/a;

    return-object p1
.end method
