.class public final enum LD0/i;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum d:LD0/i;

.field public static final enum e:LD0/i;

.field public static final enum f:LD0/i;

.field public static final enum g:LD0/i;

.field public static final enum h:LD0/i;

.field public static final enum i:LD0/i;

.field public static final enum j:LD0/i;

.field public static final synthetic k:[LD0/i;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    new-instance v0, LD0/i;

    const-string v1, "Paragraph"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LD0/i;->d:LD0/i;

    new-instance v1, LD0/i;

    const-string v2, "Span"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LD0/i;->e:LD0/i;

    new-instance v2, LD0/i;

    const-string v3, "VerbatimTts"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, LD0/i;->f:LD0/i;

    new-instance v3, LD0/i;

    const-string v4, "Url"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v3, LD0/i;->g:LD0/i;

    new-instance v4, LD0/i;

    const-string v5, "Link"

    const/4 v6, 0x4

    invoke-direct {v4, v5, v6}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v4, LD0/i;->h:LD0/i;

    new-instance v5, LD0/i;

    const-string v6, "Clickable"

    const/4 v7, 0x5

    invoke-direct {v5, v6, v7}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v5, LD0/i;->i:LD0/i;

    new-instance v6, LD0/i;

    const-string v7, "String"

    const/4 v8, 0x6

    invoke-direct {v6, v7, v8}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v6, LD0/i;->j:LD0/i;

    filled-new-array/range {v0 .. v6}, [LD0/i;

    move-result-object v0

    sput-object v0, LD0/i;->k:[LD0/i;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LD0/i;
    .locals 1

    const-class v0, LD0/i;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LD0/i;

    return-object p0
.end method

.method public static values()[LD0/i;
    .locals 1

    sget-object v0, LD0/i;->k:[LD0/i;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LD0/i;

    return-object v0
.end method
